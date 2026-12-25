package com.hridaya.repository;

import com.hridaya.model.DepartmentBudget;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DepartmentBudgetRepository extends JpaRepository<DepartmentBudget, Integer> {

    Optional<DepartmentBudget> findByDepartment(String department);
}
