package com.hridaya.dto;

import com.hridaya.model.DepartmentBudget;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record BudgetResponse (
        UUID id,
        String departmentId,
        BigDecimal monthlyLimit,
        BigDecimal currentSpend,
        BigDecimal remainingBudget,
        String currency,
        Instant updatedAt
) {
    public static BudgetResponse from(DepartmentBudget departmentBudget) {
        return new BudgetResponse(
                departmentBudget.getId(),
                departmentBudget.getDepartment(),
                departmentBudget.getMonthlyLimit(),
                departmentBudget.getCurrentSpend(),
                departmentBudget.getMonthlyLimit().subtract(departmentBudget.getCurrentSpend()),
                departmentBudget.getCurrency(),
                departmentBudget.getUpdatedAt()
        );
    }
}
