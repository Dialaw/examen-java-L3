package sn.dev.services;

import sn.dev.entities.Employee;
import sn.dev.entities.Service;
import sn.dev.repositories.EmployeeRepository;
import sn.dev.repositories.ServiceRepository;

import java.util.List;

public class ServiceService {
    private ServiceRepository repository = new ServiceRepository();
    private EmployeeRepository employeeRepository = new EmployeeRepository();
    private DepartmentService departmentService = new DepartmentService();

    public Service addService(String name, Long departmentId, Long chiefId) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom du service est requis.");
        }
        var department = departmentService.findById(departmentId).orElseThrow(() -> new IllegalArgumentException("Département non trouvé."));

        Service service = new Service();
        service.setName(name);
        service.setDepartment(department);
        if (chiefId != null) {
            Employee chief = employeeRepository.findById(chiefId).orElseThrow(() -> new IllegalArgumentException("Chef non trouvé."));
            service.setChief(chief);
        }
        return repository.save(service);
    }

    public List<Service> getAllServices() {
        return repository.findAll();
    }

    public Optional<Service> findById(Long id) {
        return repository.findById(id);
    }

    public Employee getChiefOfService(Long serviceId) {
        Service service = repository.findById(serviceId).orElseThrow(() -> new IllegalArgumentException("Service non trouvé."));
        return service.getChief();
    }
}