package com.hridaya.controller;

import com.hridaya.dto.BudgetResponse;
import com.hridaya.dto.CreateBudgetRequest;
import com.hridaya.model.DepartmentBudget;
import com.hridaya.repository.DepartmentBudgetRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/budgets")
public class DepartmentBudgetController {

    private final DepartmentBudgetRepository repository;

    public DepartmentBudgetController(DepartmentBudgetRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public ResponseEntity<BudgetResponse> create(@Valid @RequestBody CreateBudgetRequest req) {
        DepartmentBudget budget = new DepartmentBudget();
        budget.setDepartment(req.departmentId());
        budget.setMonthlyLimit(req.monthlyLimit());
        budget.setCurrency(req.currency());

        DepartmentBudget savedBudget = repository.save(budget);
        return ResponseEntity.status(HttpStatus.CREATED).body(BudgetResponse.from(savedBudget));
    }

    @GetMapping("/{departmentId}")
    public BudgetResponse findBudgetByDepartment(@PathVariable String departmentId) {
        DepartmentBudget budget = repository.findByDepartment(departmentId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Budget not found for department: " + departmentId
                ));

        return BudgetResponse.from(budget);
    }
}
