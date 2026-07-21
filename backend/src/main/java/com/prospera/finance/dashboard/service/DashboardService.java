package com.prospera.finance.dashboard.service;

import com.prospera.finance.dashboard.dto.DashboardSummaryResponse;
import com.prospera.finance.expense.repository.ExpenseRepository;
import com.prospera.finance.user.entity.User;
import com.prospera.finance.user.repository.UserRepository;
import org.springframework.stereotype.Service;
import com.prospera.finance.dashboard.dto.CategoryBreakdownResponse;
import java.util.ArrayList;
import java.util.List;

import java.math.BigDecimal;
import java.time.LocalDate;

@Service
public class DashboardService {

    private final ExpenseRepository expenseRepository;
    private final UserRepository userRepository;

    public DashboardService(
            ExpenseRepository expenseRepository,
            UserRepository userRepository) {

        this.expenseRepository = expenseRepository;
        this.userRepository = userRepository;
    }

    public DashboardSummaryResponse getSummary(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        BigDecimal totalExpenses =
                expenseRepository.getTotalExpensesByUser(user);

        LocalDate today = LocalDate.now();

        LocalDate startOfMonth =
                today.withDayOfMonth(1);

        LocalDate endOfMonth =
                today.withDayOfMonth(today.lengthOfMonth());

        BigDecimal thisMonthExpenses =
                expenseRepository.getExpensesBetweenDates(
                        user,
                        startOfMonth,
                        endOfMonth
                );

        Long expenseCount =
                expenseRepository.countByUser(user);

        String topCategory =
                expenseRepository.findTopCategoryByUser(user.getId());

        if (topCategory == null) {
            topCategory = "N/A";
        }

        return new DashboardSummaryResponse(
                totalExpenses,
                thisMonthExpenses,
                expenseCount,
                topCategory
        );
    }
    public List<CategoryBreakdownResponse> getCategoryBreakdown(String email) {

    User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));

    List<Object[]> results =
            expenseRepository.getCategoryBreakdown(user.getId());

    List<CategoryBreakdownResponse> response = new ArrayList<>();

    for (Object[] row : results) {

        String category = (String) row[0];
        BigDecimal totalAmount = (BigDecimal) row[1];

        response.add(
                new CategoryBreakdownResponse(
                        category,
                        totalAmount
                )
        );
    }

    return response;
}
}