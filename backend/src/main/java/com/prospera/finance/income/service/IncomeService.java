package com.prospera.finance.income.service;

import com.prospera.finance.common.enums.IncomeCategory;
import com.prospera.finance.income.dto.CreateIncomeRequest;
import com.prospera.finance.income.dto.IncomeResponse;
import com.prospera.finance.income.entity.Income;
import com.prospera.finance.income.repository.IncomeRepository;
import com.prospera.finance.user.entity.User;
import com.prospera.finance.user.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class IncomeService {


private final IncomeRepository incomeRepository;
private final UserRepository userRepository;

public IncomeService(
        IncomeRepository incomeRepository,
        UserRepository userRepository
) {
    this.incomeRepository = incomeRepository;
    this.userRepository = userRepository;
}

public IncomeResponse createIncome(
        CreateIncomeRequest request,
        String email
) {

    User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));

    Income income = new Income();

    income.setTitle(request.getTitle());
    income.setAmount(request.getAmount());
    income.setCategory(request.getCategory());
    income.setIncomeDate(request.getIncomeDate());
    income.setDescription(request.getDescription());
    income.setUser(user);

    Income savedIncome = incomeRepository.save(income);

    return mapToIncomeResponse(savedIncome);
}

public List<IncomeResponse> getMyIncome(String email) {

    User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));

    return incomeRepository
            .findByUserOrderByIncomeDateDesc(user)
            .stream()
            .map(this::mapToIncomeResponse)
            .toList();
}

public IncomeResponse updateIncome(
        Long id,
        CreateIncomeRequest request,
        String email
) {

    User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));

    Income income = incomeRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Income not found"));

    if (!income.getUser().getId().equals(user.getId())) {
        throw new RuntimeException(
                "You are not authorized to update this income"
        );
    }

    income.setTitle(request.getTitle());
    income.setAmount(request.getAmount());
    income.setCategory(request.getCategory());
    income.setIncomeDate(request.getIncomeDate());
    income.setDescription(request.getDescription());

    Income updatedIncome = incomeRepository.save(income);

    return mapToIncomeResponse(updatedIncome);
}

public void deleteIncome(
        Long id,
        String email
) {

    User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));

    Income income = incomeRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Income not found"));

    if (!income.getUser().getId().equals(user.getId())) {
        throw new RuntimeException(
                "You are not authorized to delete this income"
        );
    }

    incomeRepository.delete(income);
}

public List<IncomeResponse> filterIncome(
        String email,
        IncomeCategory category,
        LocalDate incomeDate
) {

    User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));

    List<Income> incomes;

    if (category != null && incomeDate != null) {

        incomes = incomeRepository
                .findByUserAndCategoryAndIncomeDateOrderByIncomeDateDesc(
                        user,
                        category,
                        incomeDate
                );

    } else if (category != null) {

        incomes = incomeRepository
                .findByUserAndCategoryOrderByIncomeDateDesc(
                        user,
                        category
                );

    } else if (incomeDate != null) {

        incomes = incomeRepository
                .findByUserAndIncomeDateOrderByIncomeDateDesc(
                        user,
                        incomeDate
                );

    } else {

        incomes = incomeRepository
                .findByUserOrderByIncomeDateDesc(user);
    }

    return incomes.stream()
            .map(this::mapToIncomeResponse)
            .toList();
}

private IncomeResponse mapToIncomeResponse(
        Income income
) {
    return new IncomeResponse(
            income.getId(),
            income.getTitle(),
            income.getAmount(),
            income.getIncomeDate(),
            income.getDescription(),
            income.getCategory()
    );
}

}
