package com.prospera.finance.expense.controller;

import com.prospera.finance.common.enums.ExpenseCategory;
import com.prospera.finance.expense.dto.CreateExpenseRequest;
import com.prospera.finance.expense.dto.DashboardResponse;
import com.prospera.finance.expense.dto.ExpenseResponse;
import com.prospera.finance.expense.dto.MonthlySpendingResponse;
import com.prospera.finance.expense.service.ExpenseService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import com.prospera.finance.expense.dto.DashboardResponse;
@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }
    @GetMapping("/dashboard")
public DashboardResponse getDashboard(
        Authentication authentication) {

    return expenseService.getDashboardStats(
            authentication.getName()
    );
}

    @PostMapping
    public ExpenseResponse createExpense(
            @Valid @RequestBody CreateExpenseRequest request,
            Authentication authentication) {

        return expenseService.createExpense(
                request,
                authentication.getName()
        );
    }
    @GetMapping
public List<ExpenseResponse> getMyExpenses(
        Authentication authentication) {

    return expenseService.getMyExpenses(
            authentication.getName()
    );
}
@PutMapping("/{id}")
public ExpenseResponse updateExpense(
        @PathVariable Long id,
        @Valid @RequestBody CreateExpenseRequest request,
        Authentication authentication) {

    return expenseService.updateExpense(
            id,
            request,
            authentication.getName()
    );
}
@DeleteMapping("/{id}")
public String deleteExpense(
        @PathVariable Long id,
        Authentication authentication) {

    expenseService.deleteExpense(
            id,
            authentication.getName()
    );

    return "Expense deleted successfully";
}
@GetMapping("/search")
public List<ExpenseResponse> searchExpenses(
        @RequestParam String keyword,
        Authentication authentication
) {
    return expenseService.searchExpenses(
            authentication.getName(),
            keyword
    );
}
@GetMapping("/filter")
public List<ExpenseResponse> filterExpenses(
        Authentication authentication,
        @RequestParam(required = false) ExpenseCategory category,
        @RequestParam(required = false) LocalDate expenseDate) {

    return expenseService.filterExpenses(
            authentication.getName(),
            category,
            expenseDate
    );
}
@GetMapping("/monthly-spending")
public List<MonthlySpendingResponse> getMonthlySpending(
        Authentication authentication
) {
    return expenseService.getMonthlySpending(
            authentication.getName()
    );
}
}