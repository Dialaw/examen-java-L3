package sn.dev.repositories;

import sn.dev.entities.Department;

public class DepartmentRepository extends GenericRepository<Department, Long> {
    public DepartmentRepository() {
        super(Department.class);
    }
}