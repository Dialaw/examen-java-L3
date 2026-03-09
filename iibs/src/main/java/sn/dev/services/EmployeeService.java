package sn.dev.services;

import sn.dev.entities.Employee;
import sn.dev.entities.Gender;
import sn.dev.entities.Service;
import sn.dev.repositories.EmployeeRepository;
import sn.dev.repositories.ServiceRepository;

import java.math.BigDecimal;
import java.util.List;

public class EmployeeService {
    private EmployeeRepository repository = new EmployeeRepository();
    private ServiceRepository serviceRepository = new ServiceRepository();

    public Employee addEmployee(String registrationNumber, String firstName, String lastName, String email, Gender gender, BigDecimal salary, Long serviceId, Long managerId) {
        if (registrationNumber == null || registrationNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Le numéro d'enregistrement est requis.");
        }
        if (firstName == null || firstName.trim().isEmpty()) {
            throw new IllegalArgumentException("Le prénom est requis.");
        }
        if (lastName == null || lastName.trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom est requis.");
        }
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("L'email est requis.");
        }
        if (gender == null) {
            throw new IllegalArgumentException("Le genre est requis.");
        }
        if (salary == null || salary.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Le salaire doit être strictement positif.");
        }
        Service service = serviceRepository.findById(serviceId).orElseThrow(() -> new IllegalArgumentException("Service non trouvé."));
        Employee manager = null;
        if (managerId != null) {
            manager = repository.findById(managerId).orElseThrow(() -> new IllegalArgumentException("Manager non trouvé."));
        }

        Employee employee = new Employee();
        employee.setRegistrationNumber(registrationNumber);
        employee.setFirstName(firstName);
        employee.setLastName(lastName);
        employee.setEmail(email);
        employee.setGender(gender);
        employee.setSalary(salary);
        employee.setService(service);
        employee.setManager(manager);

        return repository.save(employee);
    }

    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    // Autres méthodes pour les fonctionnalités métiers
    public List<Employee> getEmployeesWithDetails() {
        return repository.findEmployeesWithDetails();
    }

    public List<Employee> getEmployeesByService(Long serviceId) {
        return repository.findByService(serviceId);
    }

    public List<Employee> getEmployeesWithoutManager() {
        return repository.findWithoutManager();
    }

    public List<Employee> getChiefs() {
        return repository.findChiefs();
    }

    public List<Employee> getEmployeesBySalaryGreaterThan(BigDecimal salary) {
        return repository.findBySalaryGreaterThan(salary);
    }

    public Long countEmployeesByService(Long serviceId) {
        return repository.countEmployeesByService(serviceId);
    }

    public BigDecimal sumSalariesByService(Long serviceId) {
        return repository.sumSalariesByService(serviceId);
    }

    public Employee updateEmployeeManager(Long employeeId, Long managerId) {
        Employee employee = repository.findById(employeeId).orElseThrow(() -> new IllegalArgumentException("Employé non trouvé."));
        
        // Vérifier qu'un employé ne peut pas être son propre manager
        if (managerId != null && managerId.equals(employeeId)) {
            throw new IllegalArgumentException("Un employé ne peut pas être son propre manager.");
        }
        
        Employee manager = null;
        if (managerId != null) {
            manager = repository.findById(managerId).orElseThrow(() -> new IllegalArgumentException("Manager non trouvé."));
        }
        
        employee.setManager(manager);
        return repository.save(employee);
    }
}