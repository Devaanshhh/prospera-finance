package com.prospera.finance.expense.dto;

import java.math.BigDecimal;

public record MonthlySpendingResponse(
        String month,
        BigDecimal totalAmount
) {
}