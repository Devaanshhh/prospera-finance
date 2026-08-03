package com.prospera.finance.dashboard.controller;

import com.prospera.finance.dashboard.dto.DashboardSummaryResponse;
import com.prospera.finance.dashboard.service.DashboardService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.prospera.finance.dashboard.dto.CategoryBreakdownResponse;
import java.util.List;
import com.prospera.finance.dashboard.dto.IncomeExpenseResponse;
@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/summary")
    public DashboardSummaryResponse getSummary(Authentication authentication) {

        return dashboardService.getSummary(authentication.getName());
    }
    @GetMapping("/category-breakdown")
    public List<CategoryBreakdownResponse> getCategoryBreakdown(
        Authentication authentication) {

        return dashboardService.getCategoryBreakdown(
            authentication.getName()
    );
}
@GetMapping("/income-vs-expense")
public List<IncomeExpenseResponse> getIncomeVsExpense(
        Authentication authentication
) {
    return dashboardService.getIncomeVsExpense(
            authentication.getName()
    );
}
}