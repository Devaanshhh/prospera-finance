package com.prospera.finance.dashboard.dto;

import java.math.BigDecimal;

public class CategoryBreakdownResponse {

    private String category;
    private BigDecimal totalAmount;

    public CategoryBreakdownResponse(
            String category,
            BigDecimal totalAmount) {

        this.category = category;
        this.totalAmount = totalAmount;
    }

    public String getCategory() {
        return category;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }
}