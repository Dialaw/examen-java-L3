package sn.dev.repositories;

import jakarta.persistence.EntityManager;
import sn.dev.entities.Employee;

import java.math.BigDecimal;
import java.util.List;

public class EmployeeRepository extends GenericRepository<Employee, Long> {
    public EmployeeRepository() {
        super(Employee.class);
    }

    // Méthodes spécifiques pour les fonctionnalités métiers
    public List<Employee> findEmployeesWithDetails() {
        EntityManager em = emf.createEntityManager();
        List<Employee> employees = em.createQuery(
            "SELECT e FROM Employee e LEFT JOIN FETCH e.service s LEFT JOIN FETCH s.department d LEFT JOIN FETCH e.manager", Employee.class)
            .getResultList();
        em.close();
        return employees;
    }

    public List<Employee> findByService(Long serviceId) {
        EntityManager em = emf.createEntityManager();
        List<Employee> employees = em.createQuery(
            "SELECT e FROM Employee e WHERE e.service.id = :serviceId", Employee.class)
            .setParameter("serviceId", serviceId)
            .getResultList();
        em.close();
        return employees;
    }

    public List<Employee> findWithoutManager() {
        EntityManager em = emf.createEntityManager();
        List<Employee> employees = em.createQuery(
            "SELECT e FROM Employee e WHERE e.manager IS NULL", Employee.class)
            .getResultList();
        em.close();
        return employees;
    }

    public List<Employee> findChiefs() {
        EntityManager em = emf.createEntityManager();
        List<Employee> chiefs = em.createQuery(
            "SELECT DISTINCT e FROM Employee e WHERE e = (SELECT s.chief FROM Service s WHERE s.chief = e)", Employee.class)
            .getResultList();
        em.close();
        return chiefs;
    }

    public List<Employee> findBySalaryGreaterThan(BigDecimal salary) {
        EntityManager em = emf.createEntityManager();
        List<Employee> employees = em.createQuery(
            "SELECT e FROM Employee e WHERE e.salary > :salary", Employee.class)
            .setParameter("salary", salary)
            .getResultList();
        em.close();
        return employees;
    }

    public Long countEmployeesByService(Long serviceId) {
        EntityManager em = emf.createEntityManager();
        Long count = em.createQuery(
            "SELECT COUNT(e) FROM Employee e WHERE e.service.id = :serviceId", Long.class)
            .setParameter("serviceId", serviceId)
            .getSingleResult();
        em.close();
        return count;
    }

    public BigDecimal sumSalariesByService(Long serviceId) {
        EntityManager em = emf.createEntityManager();
        BigDecimal sum = em.createQuery(
            "SELECT SUM(e.salary) FROM Employee e WHERE e.service.id = :serviceId", BigDecimal.class)
            .setParameter("serviceId", serviceId)
            .getSingleResult();
        em.close();
        return sum != null ? sum : BigDecimal.ZERO;
    }
}