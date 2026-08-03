package com.prospera.finance.income.dto;

import java.math.BigDecimal;

public class MonthlyIncomeResponse {

    private String month;
    private BigDecimal totalAmount;

    public MonthlyIncomeResponse(
            String month,
            BigDecimal totalAmount
    ) {
        this.month = month;
        this.totalAmount = totalAmount;
    }

    public String getMonth() {
        return month;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }
}