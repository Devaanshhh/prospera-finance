package com.prospera.finance.income.controller;

import com.prospera.finance.common.enums.IncomeCategory;
import com.prospera.finance.income.dto.CreateIncomeRequest;
import com.prospera.finance.income.dto.IncomeResponse;
import com.prospera.finance.income.dto.MonthlyIncomeResponse;
import com.prospera.finance.income.service.IncomeService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/income")
public class IncomeController {

private final IncomeService incomeService;

public IncomeController(IncomeService incomeService) {
    this.incomeService = incomeService;
}

@PostMapping
public IncomeResponse createIncome(
        @Valid @RequestBody CreateIncomeRequest request,
        Authentication authentication
) {
    return incomeService.createIncome(
            request,
            authentication.getName()
    );
}

@GetMapping
public List<IncomeResponse> getMyIncome(
        Authentication authentication
) {
    return incomeService.getMyIncome(
            authentication.getName()
    );
}

@PutMapping("/{id}")
public IncomeResponse updateIncome(
        @PathVariable Long id,
        @Valid @RequestBody CreateIncomeRequest request,
        Authentication authentication
) {
    return incomeService.updateIncome(
            id,
            request,
            authentication.getName()
    );
}

@DeleteMapping("/{id}")
public String deleteIncome(
        @PathVariable Long id,
        Authentication authentication
) {
    incomeService.deleteIncome(
            id,
            authentication.getName()
    );

    return "Income deleted successfully";
}

@GetMapping("/filter")
public List<IncomeResponse> filterIncome(
        Authentication authentication,
        @RequestParam(required = false) IncomeCategory category,
        @RequestParam(required = false) LocalDate incomeDate
) {
    return incomeService.filterIncome(
            authentication.getName(),
            category,
            incomeDate
    );
}
@GetMapping("/monthly-income")
public List<MonthlyIncomeResponse> getMonthlyIncome(
        Authentication authentication
) {
    return incomeService.getMonthlyIncome(
            authentication.getName()
    );
}
}
