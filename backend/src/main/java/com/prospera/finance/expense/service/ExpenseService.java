package com.prospera.finance.expense.service;

import com.prospera.finance.expense.dto.CreateExpenseRequest;
import com.prospera.finance.expense.dto.DashboardResponse;
import com.prospera.finance.expense.dto.ExpenseResponse;
import com.prospera.finance.expense.dto.MonthlySpendingResponse;
import com.prospera.finance.expense.entity.Expense;
import com.prospera.finance.expense.repository.ExpenseRepository;
import com.prospera.finance.user.entity.User;
import com.prospera.finance.user.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.math.BigDecimal;
import java.time.LocalDate;
import com.prospera.finance.common.enums.ExpenseCategory;
@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final UserRepository userRepository;

    public ExpenseService(
            ExpenseRepository expenseRepository,
            UserRepository userRepository) {

        this.expenseRepository = expenseRepository;
        this.userRepository = userRepository;
    }

    public ExpenseResponse createExpense(
            CreateExpenseRequest request,
            String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Expense expense = new Expense();

        expense.setTitle(request.getTitle());
        expense.setAmount(request.getAmount());
        expense.setExpenseDate(request.getExpenseDate());
        expense.setDescription(request.getDescription());
        expense.setCategory(request.getCategory());
        expense.setUser(user);

        Expense savedExpense = expenseRepository.save(expense);

        return new ExpenseResponse(
        savedExpense.getId(),
        savedExpense.getTitle(),
        savedExpense.getAmount(),
        savedExpense.getExpenseDate(),
        savedExpense.getDescription(),
        savedExpense.getCategory()
        );
    }
    public List<ExpenseResponse> getMyExpenses(String email) {

    User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));

    return expenseRepository.findByUser(user)
            .stream()
            .map(expense -> new ExpenseResponse(
                    expense.getId(),
                    expense.getTitle(),
                    expense.getAmount(),
                    expense.getExpenseDate(),
                    expense.getDescription(),
                    expense.getCategory()
            ))
            .toList();
    }
    public ExpenseResponse updateExpense(
        Long id,
        CreateExpenseRequest request,
        String email) {

    User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));

    Expense expense = expenseRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Expense not found"));

    if (!expense.getUser().getId().equals(user.getId())) {
        throw new RuntimeException("You are not authorized to update this expense");
    }

    expense.setTitle(request.getTitle());
    expense.setAmount(request.getAmount());
    expense.setExpenseDate(request.getExpenseDate());
    expense.setDescription(request.getDescription());
    expense.setCategory(request.getCategory());
    Expense updatedExpense = expenseRepository.save(expense);

    return new ExpenseResponse(
            updatedExpense.getId(),
            updatedExpense.getTitle(),
            updatedExpense.getAmount(),
            updatedExpense.getExpenseDate(),
            updatedExpense.getDescription(),
            updatedExpense.getCategory()
    );
}
public void deleteExpense(Long id, String email) {

    User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));

    Expense expense = expenseRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Expense not found"));

    if (!expense.getUser().getId().equals(user.getId())) {
        throw new RuntimeException("You are not authorized to delete this expense");
    }

    expenseRepository.delete(expense);
}
        public DashboardResponse getDashboardStats(String email) {

    User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));

    BigDecimal totalExpenses =
            expenseRepository.getTotalExpensesByUser(user);

    BigDecimal monthlyExpenses =
            expenseRepository.getExpensesBetweenDates(
                    user,
                    LocalDate.now().withDayOfMonth(1),
                    LocalDate.now()
            );

    long totalTransactions =
            expenseRepository.countByUser(user);

        String topCategory =
        expenseRepository.findTopCategoryByUser(user.getId());

    return new DashboardResponse(
        totalExpenses,
        monthlyExpenses,
        totalTransactions,
        topCategory != null ? topCategory : "N/A"
    );
}
public List<ExpenseResponse> searchExpenses(
        String email,
        String keyword
) {

    User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));

    return expenseRepository
            .searchExpenses(user, keyword)
            .stream()
            .map(expense -> new ExpenseResponse(
                    expense.getId(),
                    expense.getTitle(),
                    expense.getAmount(),
                    expense.getExpenseDate(),
                    expense.getDescription(),
                    expense.getCategory()
            ))
            .toList();
}
public List<ExpenseResponse> filterExpenses(
        String email,
        ExpenseCategory category,
        LocalDate expenseDate
) {

    User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));

    List<Expense> expenses;

    if (category == null) {
        expenses = expenseRepository.findByUserOrderByExpenseDateDesc(user);
    } else {
        expenses = expenseRepository.findByUserAndCategoryOrderByExpenseDateDesc(
                user,
                category
        );
    }

    return expenses.stream()
            .map(expense -> new ExpenseResponse(
                    expense.getId(),
                    expense.getTitle(),
                    expense.getAmount(),
                    expense.getExpenseDate(),
                    expense.getDescription(),
                    expense.getCategory()
            ))
            .toList();
}
public List<MonthlySpendingResponse> getMonthlySpending(
        String email
) {
    User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));

    return expenseRepository
            .getMonthlySpending(user.getId())
            .stream()
            .map(row -> new MonthlySpendingResponse(
                    row[0].toString(),
                    new BigDecimal(row[1].toString())
            ))
            .toList();
}
}