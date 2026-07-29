package com.prospera.finance.income.repository;

import com.prospera.finance.common.enums.IncomeCategory;
import com.prospera.finance.income.entity.Income;
import com.prospera.finance.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface IncomeRepository extends JpaRepository<Income, Long> {

List<Income> findByUserOrderByIncomeDateDesc(User user);

List<Income> findByUserAndCategoryOrderByIncomeDateDesc(
        User user,
        IncomeCategory category
);

List<Income> findByUserAndIncomeDateOrderByIncomeDateDesc(
        User user,
        LocalDate incomeDate
);

List<Income> findByUserAndCategoryAndIncomeDateOrderByIncomeDateDesc(
        User user,
        IncomeCategory category,
        LocalDate incomeDate
);

}
