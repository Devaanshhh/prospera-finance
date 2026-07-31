package com.prospera.finance.budget.dto;

import com.prospera.finance.common.enums.ExpenseCategory;

import java.math.BigDecimal;
import java.time.LocalDate;

public class BudgetResponse {

    private Long id;

    private ExpenseCategory category;

    private BigDecimal budgetAmount;

    private BigDecimal spentAmount;

    private BigDecimal remainingAmount;

    private double percentageUsed;

    private LocalDate budgetMonth;

    public BudgetResponse(
            Long id,
            ExpenseCategory category,
            BigDecimal budgetAmount,
            BigDecimal spentAmount,
            BigDecimal remainingAmount,
            double percentageUsed,
            LocalDate budgetMonth
    ) {
        this.id = id;
        this.category = category;
        this.budgetAmount = budgetAmount;
        this.spentAmount = spentAmount;
        this.remainingAmount = remainingAmount;
        this.percentageUsed = percentageUsed;
        this.budgetMonth = budgetMonth;
    }

    public Long getId() {
        return id;
    }

    public ExpenseCategory getCategory() {
        return category;
    }

    public BigDecimal getBudgetAmount() {
        return budgetAmount;
    }

    public BigDecimal getSpentAmount() {
        return spentAmount;
    }

    public BigDecimal getRemainingAmount() {
        return remainingAmount;
    }

    public double getPercentageUsed() {
        return percentageUsed;
    }

    public LocalDate getBudgetMonth() {
        return budgetMonth;
    }
}