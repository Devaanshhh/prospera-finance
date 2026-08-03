package com.prospera.finance.expense.repository;

import com.prospera.finance.common.enums.ExpenseCategory;
import com.prospera.finance.expense.entity.Expense;
import com.prospera.finance.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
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
            @Param("endDate") LocalDate endDate
    );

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

    @Query("""
        SELECT e
        FROM Expense e
        WHERE e.user = :user
        AND (
            LOWER(e.title) LIKE LOWER(CONCAT('%', :keyword, '%'))
            OR LOWER(COALESCE(e.description, '')) LIKE LOWER(CONCAT('%', :keyword, '%'))
            OR LOWER(CAST(e.category AS string)) LIKE LOWER(CONCAT('%', :keyword, '%'))
        )
        ORDER BY e.expenseDate DESC
        """)
    List<Expense> searchExpenses(
            @Param("user") User user,
            @Param("keyword") String keyword
    );

    List<Expense> findByUserOrderByExpenseDateDesc(User user);

    List<Expense> findByUserAndCategoryOrderByExpenseDateDesc(
            User user,
            ExpenseCategory category
    );

    List<Expense> findByUserAndExpenseDateOrderByExpenseDateDesc(
            User user,
            LocalDate expenseDate
    );

    List<Expense> findByUserAndCategoryAndExpenseDateOrderByExpenseDateDesc(
            User user,
            ExpenseCategory category,
            LocalDate expenseDate
    );
    @Query("""
    SELECT COALESCE(SUM(e.amount), 0)
    FROM Expense e
    WHERE e.user = :user
    AND e.category = :category
    AND e.expenseDate BETWEEN :startDate AND :endDate
    """)
BigDecimal getCategoryExpensesBetweenDates(
        @Param("user") User user,
        @Param("category") ExpenseCategory category,
        @Param("startDate") LocalDate startDate,
        @Param("endDate") LocalDate endDate
);
@Query(value = """
        SELECT
            TO_CHAR(expense_date, 'Mon') AS month,
            COALESCE(SUM(amount), 0) AS total_amount
        FROM expenses
        WHERE user_id = :userId
        AND expense_date >= CURRENT_DATE - INTERVAL '5 months'
        GROUP BY
            DATE_TRUNC('month', expense_date),
            TO_CHAR(expense_date, 'Mon')
        ORDER BY
            DATE_TRUNC('month', expense_date)
        """, nativeQuery = true)
List<Object[]> getMonthlySpending(
        @Param("userId") Long userId
);
}