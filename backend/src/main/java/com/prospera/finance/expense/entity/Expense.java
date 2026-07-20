package com.prospera.finance.expense.entity;

import com.prospera.finance.common.entity.BaseEntity;
import com.prospera.finance.common.enums.ExpenseCategory;
import com.prospera.finance.user.entity.User;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "expenses")
public class Expense extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal amount;

    @Column(nullable = false)
    private LocalDate expenseDate;

    @Column(length = 255)
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ExpenseCategory category;

    public Expense() {
    }

    public Expense(Long id,
               String title,
               BigDecimal amount,
               LocalDate expenseDate,
               String description,
               User user,
               ExpenseCategory category) {
    this.id = id;
    this.title = title;
    this.amount = amount;
    this.expenseDate = expenseDate;
    this.description = description;
    this.user = user;
    this.category = category;
}

    public Long getId() {
        return id;
    }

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

    public LocalDate getExpenseDate() {
        return expenseDate;
    }

    public void setExpenseDate(LocalDate expenseDate) {
        this.expenseDate = expenseDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
    public ExpenseCategory getCategory() {
    return category;
}

public void setCategory(ExpenseCategory category) {
    this.category = category;
}
}