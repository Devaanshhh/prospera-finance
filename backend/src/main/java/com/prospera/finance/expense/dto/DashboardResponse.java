package com.prospera.finance.expense.dto;

import java.math.BigDecimal;

public class DashboardResponse {

    private BigDecimal totalExpenses;
    private BigDecimal monthlyExpenses;
    private long totalTransactions;
    private String topCategory;

    public DashboardResponse(
            BigDecimal totalExpenses,
            BigDecimal monthlyExpenses,
            long totalTransactions,
            String topCategory
    ) {
        this.totalExpenses = totalExpenses;
        this.monthlyExpenses = monthlyExpenses;
        this.totalTransactions = totalTransactions;
        this.topCategory = topCategory;
    }

    public BigDecimal getTotalExpenses() {
        return totalExpenses;
    }

    public BigDecimal getMonthlyExpenses() {
        return monthlyExpenses;
    }

    public long getTotalTransactions() {
        return totalTransactions;
    }

    public String getTopCategory() {
        return topCategory;
    }
}