package com.prospera.finance.expense.repository;

import com.prospera.finance.expense.entity.Expense;
import com.prospera.finance.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.math.BigDecimal;
import java.time.LocalDate;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    List<Expense> findByUser(User user);
    @Query("""
SELECT COALESCE(SUM(e.amount), 0)
FROM Expense e
WHERE e.user = :user
""")
BigDecimal getTotalExpensesByUser(@Param("user") User user);

@Query("""
SELECT COALESCE(SUM(e.amount), 0)
FROM Expense e
WHERE e.user = :user
AND e.expenseDate BETWEEN :startDate AND :endDate
""")
BigDecimal getExpensesBetweenDates(
        @Param("user") User user,
        @Param("startDate") LocalDate startDate,
        @Param("endDate") LocalDate endDate);

        long countByUser(User user);
        @Query(value = """
SELECT category
FROM expenses
WHERE user_id = :userId
GROUP BY category
ORDER BY COUNT(*) DESC
LIMIT 1
""", nativeQuery = true)
String findTopCategoryByUser(@Param("userId") Long userId);

@Query(value = """
SELECT category, SUM(amount)
FROM expenses
WHERE user_id = :userId
GROUP BY category
ORDER BY SUM(amount) DESC
""", nativeQuery = true)
List<Object[]> getCategoryBreakdown(@Param("userId") Long userId);
        }