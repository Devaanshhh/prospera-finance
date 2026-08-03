package com.prospera.finance.dashboard.service;

import com.prospera.finance.dashboard.dto.CategoryBreakdownResponse;
import com.prospera.finance.dashboard.dto.DashboardSummaryResponse;
import com.prospera.finance.dashboard.dto.IncomeExpenseResponse;

import com.prospera.finance.expense.repository.ExpenseRepository;
import com.prospera.finance.income.repository.IncomeRepository;

import com.prospera.finance.user.entity.User;
import com.prospera.finance.user.repository.UserRepository;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class DashboardService {

    private final ExpenseRepository expenseRepository;
    private final IncomeRepository incomeRepository;
    private final UserRepository userRepository;

    public DashboardService(
            ExpenseRepository expenseRepository,
            IncomeRepository incomeRepository,
            UserRepository userRepository
    ) {

        this.expenseRepository = expenseRepository;
        this.incomeRepository = incomeRepository;
        this.userRepository = userRepository;
    }

    public DashboardSummaryResponse getSummary(
            String email
    ) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(
                        () -> new RuntimeException(
                                "User not found"
                        )
                );

        BigDecimal totalExpenses =
                expenseRepository
                        .getTotalExpensesByUser(user);

        LocalDate today = LocalDate.now();

        LocalDate startOfMonth =
                today.withDayOfMonth(1);

        LocalDate endOfMonth =
                today.withDayOfMonth(
                        today.lengthOfMonth()
                );

        BigDecimal thisMonthExpenses =
                expenseRepository
                        .getExpensesBetweenDates(
                                user,
                                startOfMonth,
                                endOfMonth
                        );

        Long expenseCount =
                expenseRepository.countByUser(user);

        String topCategory =
                expenseRepository
                        .findTopCategoryByUser(
                                user.getId()
                        );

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

    public List<CategoryBreakdownResponse>
    getCategoryBreakdown(
            String email
    ) {

        User user = userRepository
                .findByEmail(email)
                .orElseThrow(
                        () -> new RuntimeException(
                                "User not found"
                        )
                );

        List<Object[]> results =
                expenseRepository
                        .getCategoryBreakdown(
                                user.getId()
                        );

        List<CategoryBreakdownResponse>
                response =
                new ArrayList<>();

        for (Object[] row : results) {

            String category =
                    (String) row[0];

            BigDecimal totalAmount =
                    (BigDecimal) row[1];

            response.add(
                    new CategoryBreakdownResponse(
                            category,
                            totalAmount
                    )
            );
        }

        return response;
    }

    public List<IncomeExpenseResponse>
    getIncomeVsExpense(
            String email
    ) {

        User user = userRepository
                .findByEmail(email)
                .orElseThrow(
                        () -> new RuntimeException(
                                "User not found"
                        )
                );

        Map<String, BigDecimal>
                incomeMap =
                new LinkedHashMap<>();

        Map<String, BigDecimal>
                expenseMap =
                new LinkedHashMap<>();

        incomeRepository
                .getMonthlyIncome(
                        user.getId()
                )
                .forEach(row -> {

                    String month =
                            (String) row[0];

                    BigDecimal amount =
                            (BigDecimal) row[1];

                    incomeMap.put(
                            month,
                            amount
                    );
                });

        expenseRepository
                .getMonthlySpending(
                        user.getId()
                )
                .forEach(row -> {

                    String month =
                            (String) row[0];

                    BigDecimal amount =
                            (BigDecimal) row[1];

                    expenseMap.put(
                            month,
                            amount
                    );
                });

        Map<String, IncomeExpenseResponse>
                combinedData =
                new LinkedHashMap<>();

        incomeMap.forEach(
                (month, income) ->

                        combinedData.put(
                                month,
                                new IncomeExpenseResponse(
                                        month,
                                        income,
                                        expenseMap
                                                .getOrDefault(
                                                        month,
                                                        BigDecimal.ZERO
                                                )
                                )
                        )
        );

        expenseMap.forEach(
                (month, expense) ->

                        combinedData.putIfAbsent(
                                month,
                                new IncomeExpenseResponse(
                                        month,
                                        BigDecimal.ZERO,
                                        expense
                                )
                        )
        );

        return combinedData
                .values()
                .stream()
                .toList();
    }
}