package com.prospera.finance.budget.controller;

import com.prospera.finance.budget.dto.BudgetResponse;
import com.prospera.finance.budget.dto.CreateBudgetRequest;
import com.prospera.finance.budget.service.BudgetService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/budgets")
public class BudgetController {

    private final BudgetService budgetService;

    public BudgetController(BudgetService budgetService) {
        this.budgetService = budgetService;
    }

    @PostMapping
    public BudgetResponse createBudget(
            @Valid @RequestBody CreateBudgetRequest request,
            Authentication authentication
    ) {
        return budgetService.createBudget(
                request,
                authentication.getName()
        );
    }

    @GetMapping
    public List<BudgetResponse> getMyBudgets(
            Authentication authentication
    ) {
        return budgetService.getMyBudgets(
                authentication.getName()
        );
    }

    @PutMapping("/{id}")
    public BudgetResponse updateBudget(
            @PathVariable Long id,
            @Valid @RequestBody CreateBudgetRequest request,
            Authentication authentication
    ) {
        return budgetService.updateBudget(
                id,
                request,
                authentication.getName()
        );
    }

    @DeleteMapping("/{id}")
    public String deleteBudget(
            @PathVariable Long id,
            Authentication authentication
    ) {
        budgetService.deleteBudget(
                id,
                authentication.getName()
        );

        return "Budget deleted successfully";
    }
}