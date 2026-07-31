package com.prospera.finance.budget.service;

import com.prospera.finance.budget.dto.BudgetResponse;
import com.prospera.finance.budget.dto.CreateBudgetRequest;
import com.prospera.finance.budget.entity.Budget;
import com.prospera.finance.budget.repository.BudgetRepository;
import com.prospera.finance.expense.repository.ExpenseRepository;
import com.prospera.finance.user.entity.User;
import com.prospera.finance.user.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

@Service
public class BudgetService {

    private final BudgetRepository budgetRepository;
    private final ExpenseRepository expenseRepository;
    private final UserRepository userRepository;

    public BudgetService(
            BudgetRepository budgetRepository,
            ExpenseRepository expenseRepository,
            UserRepository userRepository
    ) {
        this.budgetRepository = budgetRepository;
        this.expenseRepository = expenseRepository;
        this.userRepository = userRepository;
    }

    public BudgetResponse createBudget(
            CreateBudgetRequest request,
            String email
    ) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        LocalDate budgetMonth = request.getBudgetMonth()
                .withDayOfMonth(1);

        boolean budgetExists = budgetRepository
                .findByUserAndCategoryAndBudgetMonth(
                        user,
                        request.getCategory(),
                        budgetMonth
                )
                .isPresent();

        if (budgetExists) {
            throw new RuntimeException(
                    "A budget already exists for this category and month"
            );
        }

        Budget budget = new Budget();

        budget.setCategory(request.getCategory());
        budget.setAmount(request.getAmount());
        budget.setBudgetMonth(budgetMonth);
        budget.setUser(user);

        Budget savedBudget = budgetRepository.save(budget);

        return convertToResponse(savedBudget);
    }

    public List<BudgetResponse> getMyBudgets(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return budgetRepository
                .findByUserOrderByBudgetMonthDesc(user)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    private BudgetResponse convertToResponse(Budget budget) {

        YearMonth yearMonth =
                YearMonth.from(budget.getBudgetMonth());

        LocalDate startDate =
                yearMonth.atDay(1);

        LocalDate endDate =
                yearMonth.atEndOfMonth();

        BigDecimal spentAmount =
                expenseRepository.getCategoryExpensesBetweenDates(
                        budget.getUser(),
                        budget.getCategory(),
                        startDate,
                        endDate
                );

        BigDecimal remainingAmount =
                budget.getAmount().subtract(spentAmount);

        double percentageUsed = 0;

        if (budget.getAmount().compareTo(BigDecimal.ZERO) > 0) {

            percentageUsed = spentAmount
                    .multiply(BigDecimal.valueOf(100))
                    .divide(
                            budget.getAmount(),
                            2,
                            RoundingMode.HALF_UP
                    )
                    .doubleValue();
        }

        return new BudgetResponse(
                budget.getId(),
                budget.getCategory(),
                budget.getAmount(),
                spentAmount,
                remainingAmount,
                percentageUsed,
                budget.getBudgetMonth()
        );
    }
    public BudgetResponse updateBudget(
        Long id,
        CreateBudgetRequest request,
        String email
) {

    User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));

    Budget budget = budgetRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Budget not found"));

    if (!budget.getUser().getId().equals(user.getId())) {
        throw new RuntimeException(
                "You are not authorized to update this budget"
        );
    }

    LocalDate budgetMonth = request.getBudgetMonth()
            .withDayOfMonth(1);

    boolean duplicateBudgetExists = budgetRepository
            .findByUserAndCategoryAndBudgetMonth(
                    user,
                    request.getCategory(),
                    budgetMonth
            )
            .filter(existingBudget ->
                    !existingBudget.getId().equals(id)
            )
            .isPresent();

    if (duplicateBudgetExists) {
        throw new RuntimeException(
                "A budget already exists for this category and month"
        );
    }

    budget.setCategory(request.getCategory());
    budget.setAmount(request.getAmount());
    budget.setBudgetMonth(budgetMonth);

    Budget updatedBudget = budgetRepository.save(budget);

    return convertToResponse(updatedBudget);
}

public void deleteBudget(
        Long id,
        String email
) {

    User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));

    Budget budget = budgetRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Budget not found"));

    if (!budget.getUser().getId().equals(user.getId())) {
        throw new RuntimeException(
                "You are not authorized to delete this budget"
        );
    }

    budgetRepository.delete(budget);
}
}