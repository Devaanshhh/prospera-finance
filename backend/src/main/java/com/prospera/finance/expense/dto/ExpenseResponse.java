package com.prospera.finance.expense.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import com.prospera.finance.common.enums.ExpenseCategory;

public class ExpenseResponse {

    private Long id;
    private String title;
    private BigDecimal amount;
    private LocalDate expenseDate;
    private String description;
    private ExpenseCategory category;
    public ExpenseResponse(Long id,
                           String title,
                           BigDecimal amount,
                           LocalDate expenseDate,
                           String description,
                        ExpenseCategory category) {
        this.id = id;
        this.title = title;
        this.amount = amount;
        this.expenseDate = expenseDate;
        this.description = description;
        this.category = category;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public LocalDate getExpenseDate() {
        return expenseDate;
    }

    public String getDescription() {
        return description;
    }
    public ExpenseCategory getCategory() {
    return category;
}
}