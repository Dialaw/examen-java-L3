package sn.dev.services;

import sn.dev.entities.Department;
import sn.dev.repositories.DepartmentRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class DepartmentService {
    private DepartmentRepository repository = new DepartmentRepository();

    public Department addDepartment(String name, BigDecimal budget) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom du département est requis.");
        }
        if (budget == null || budget.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Le budget doit être strictement positif.");
        }
        Department department = new Department();
        department.setName(name);
        department.setBudget(budget);
        return repository.save(department);
    }

    public List<Department> getAllDepartments() {
        return repository.findAll();
    }

    public Optional<Department> findById(Long id) {
        return repository.findById(id);
    }
}