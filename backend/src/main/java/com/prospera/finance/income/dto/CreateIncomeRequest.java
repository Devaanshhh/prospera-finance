package com.prospera.finance.income.dto;

import com.prospera.finance.common.enums.IncomeCategory;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

public class CreateIncomeRequest {

@NotBlank(message = "Title is required")
private String title;

@NotNull(message = "Amount is required")
@DecimalMin(value = "0.01", message = "Amount must be greater than 0")
private BigDecimal amount;

@NotNull(message = "Category is required")
private IncomeCategory category;

@NotNull(message = "Income date is required")
private LocalDate incomeDate;

private String description;

public String getTitle() {
    return title;
}

public void setTitle(String title) {
    this.title = title;
}

public BigDecimal getAmount() {
    return amount;
}

public void setAmount(BigDecimal amount) {
    this.amount = amount;
}

public IncomeCategory getCategory() {
    return category;
}

public void setCategory(IncomeCategory category) {
    this.category = category;
}

public LocalDate getIncomeDate() {
    return incomeDate;
}

public void setIncomeDate(LocalDate incomeDate) {
    this.incomeDate = incomeDate;
}

public String getDescription() {
    return description;
}

public void setDescription(String description) {
    this.description = description;
}

}
