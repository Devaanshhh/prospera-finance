package com.prospera.finance.income.dto;

import com.prospera.finance.common.enums.IncomeCategory;

import java.math.BigDecimal;
import java.time.LocalDate;

public class IncomeResponse {


private Long id;
private String title;
private BigDecimal amount;
private LocalDate incomeDate;
private String description;
private IncomeCategory category;

public IncomeResponse(
        Long id,
        String title,
        BigDecimal amount,
        LocalDate incomeDate,
        String description,
        IncomeCategory category
) {
    this.id = id;
    this.title = title;
    this.amount = amount;
    this.incomeDate = incomeDate;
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

public LocalDate getIncomeDate() {
    return incomeDate;
}

public String getDescription() {
    return description;
}

public IncomeCategory getCategory() {
    return category;
}


}
