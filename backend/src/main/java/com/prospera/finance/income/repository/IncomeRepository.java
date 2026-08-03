package com.prospera.finance.income.repository;

import com.prospera.finance.common.enums.IncomeCategory;
import com.prospera.finance.income.entity.Income;
import com.prospera.finance.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface IncomeRepository
        extends JpaRepository<Income, Long> {

    List<Income> findByUserOrderByIncomeDateDesc(
            User user
    );

    List<Income> findByUserAndCategoryOrderByIncomeDateDesc(
            User user,
            IncomeCategory category
    );

    List<Income> findByUserAndIncomeDateOrderByIncomeDateDesc(
            User user,
            LocalDate incomeDate
    );

    List<Income>
    findByUserAndCategoryAndIncomeDateOrderByIncomeDateDesc(
            User user,
            IncomeCategory category,
            LocalDate incomeDate
    );

    @Query(value = """
        SELECT
            TO_CHAR(income_date, 'Mon') AS month,
            SUM(amount) AS totalAmount
        FROM incomes
        WHERE user_id = :userId
        GROUP BY
            EXTRACT(YEAR FROM income_date),
            EXTRACT(MONTH FROM income_date),
            TO_CHAR(income_date, 'Mon')
        ORDER BY
            EXTRACT(YEAR FROM income_date),
            EXTRACT(MONTH FROM income_date)
        """, nativeQuery = true)
    List<Object[]> getMonthlyIncome(
            @Param("userId") Long userId
    );
}