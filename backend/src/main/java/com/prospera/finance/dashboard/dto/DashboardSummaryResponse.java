package com.prospera.finance.dashboard.dto;

import java.math.BigDecimal;

public class DashboardSummaryResponse {

    private BigDecimal totalExpenses;
    private BigDecimal thisMonthExpenses;
    private Long expenseCount;
    private String topCategory;

    public DashboardSummaryResponse(
            BigDecimal totalExpenses,
            BigDecimal thisMonthExpenses,
            Long expenseCount,
            String topCategory) {

        this.totalExpenses = totalExpenses;
        this.thisMonthExpenses = thisMonthExpenses;
        this.expenseCount = expenseCount;
        this.topCategory = topCategory;
    }

    public BigDecimal getTotalExpenses() {
        return totalExpenses;
    }

    public BigDecimal getThisMonthExpenses() {
        return thisMonthExpenses;
    }

    public Long getExpenseCount() {
        return expenseCount;
    }

    public String getTopCategory() {
        return topCategory;
    }
}