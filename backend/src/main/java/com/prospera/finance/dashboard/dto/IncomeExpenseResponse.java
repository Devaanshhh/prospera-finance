package com.prospera.finance.dashboard.dto;

import java.math.BigDecimal;

public class IncomeExpenseResponse {

    private String month;
    private BigDecimal income;
    private BigDecimal expense;

    public IncomeExpenseResponse(
            String month,
            BigDecimal income,
            BigDecimal expense
    ) {
        this.month = month;
        this.income = income;
        this.expense = expense;
    }

    public String getMonth() {
        return month;
    }

    public BigDecimal getIncome() {
        return income;
    }

    public BigDecimal getExpense() {
        return expense;
    }
}