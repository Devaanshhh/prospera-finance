package com.prospera.finance.budget.repository;

import com.prospera.finance.budget.entity.Budget;
import com.prospera.finance.common.enums.ExpenseCategory;
import com.prospera.finance.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface BudgetRepository extends JpaRepository<Budget, Long> {

    List<Budget> findByUserOrderByBudgetMonthDesc(User user);

    Optional<Budget> findByUserAndCategoryAndBudgetMonth(
            User user,
            ExpenseCategory category,
            LocalDate budgetMonth
    );
}