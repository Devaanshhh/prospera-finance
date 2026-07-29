package com.prospera.finance.income.entity;

import com.prospera.finance.common.enums.IncomeCategory;
import com.prospera.finance.user.entity.User;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "incomes")
public class Income {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

@Column(nullable = false)
private String title;

@Column(nullable = false, precision = 12, scale = 2)
private BigDecimal amount;

@Enumerated(EnumType.STRING)
@Column(nullable = false)
private IncomeCategory category;

@Column(nullable = false)
private LocalDate incomeDate;

@Column(length = 1000)
private String description;

@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "user_id", nullable = false)
private User user;

@Column(nullable = false, updatable = false)
private LocalDateTime createdAt;

@Column(nullable = false)
private LocalDateTime updatedAt;

@PrePersist
protected void onCreate() {
    createdAt = LocalDateTime.now();
    updatedAt = LocalDateTime.now();
}

@PreUpdate
protected void onUpdate() {
    updatedAt = LocalDateTime.now();
}

public Long getId() {
    return id;
}

public void setId(Long id) {
    this.id = id;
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

public User getUser() {
    return user;
}

public void setUser(User user) {
    this.user = user;
}

public LocalDateTime getCreatedAt() {
    return createdAt;
}

public LocalDateTime getUpdatedAt() {
    return updatedAt;
}

}
