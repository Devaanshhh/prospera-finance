package com.prospera.finance.expense.repository;

import com.prospera.finance.expense.entity.Expense;
import com.prospera.finance.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    List<Expense> findByUser(User user);
}