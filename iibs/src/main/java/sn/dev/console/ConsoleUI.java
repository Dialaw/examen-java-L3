package sn.dev.console;

import sn.dev.entities.Employee;
import sn.dev.entities.Gender;
import sn.dev.entities.Service;
import sn.dev.services.DepartmentService;
import sn.dev.services.EmployeeService;
import sn.dev.services.ServiceService;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class ConsoleUI {
    private Scanner scanner = new Scanner(System.in);
    private DepartmentService departmentService = new DepartmentService();
    private ServiceService serviceService = new ServiceService();
    private EmployeeService employeeService = new EmployeeService();

    public void start() {
        while (true) {
            System.out.println("\n=== Menu Principal ===");
            System.out.println("1. Gérer les Départements");
            System.out.println("2. Gérer les Services");
            System.out.println("3. Gérer les Employés");
            System.out.println("4. Fonctionnalités Métier");
            System.out.println("0. Quitter");
            System.out.print("Choix : ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    manageDepartments();
                    break;
                case 2:
                    manageServices();
                    break;
                case 3:
                    manageEmployees();
                    break;
                case 4:
                    businessFeatures();
                    break;
                case 0:
                    System.out.println("Au revoir!");
                    return;
                default:
                    System.out.println("Choix invalide.");
            }
        }
    }

    private void manageDepartments() {
        System.out.println("\n=== Gestion des Départements ===");
        System.out.println("1. Ajouter un département");
        System.out.println("2. Lister les départements");
        System.out.print("Choix : ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1:
                addDepartment();
                break;
            case 2:
                listDepartments();
                break;
            default:
                System.out.println("Choix invalide.");
        }
    }

    private void addDepartment() {
        System.out.print("Nom du département : ");
        String name = scanner.nextLine();
        System.out.print("Budget : ");
        BigDecimal budget = scanner.nextBigDecimal();
        scanner.nextLine();

        try {
            departmentService.addDepartment(name, budget);
            System.out.println("Département ajouté avec succès.");
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    private void listDepartments() {
        List<sn.dev.entities.Department> departments = departmentService.getAllDepartments();
        for (sn.dev.entities.Department d : departments) {
            System.out.println(d.getId() + " - " + d.getName() + " - Budget: " + d.getBudget());
        }
    }

    private void manageServices() {
        System.out.println("\n=== Gestion des Services ===");
        System.out.println("1. Ajouter un service");
        System.out.println("2. Lister les services");
        System.out.print("Choix : ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1:
                addService();
                break;
            case 2:
                listServices();
                break;
            default:
                System.out.println("Choix invalide.");
        }
    }

    private void addService() {
        System.out.print("Nom du service : ");
        String name = scanner.nextLine();
        System.out.print("ID du département : ");
        Long deptId = scanner.nextLong();
        scanner.nextLine();
        System.out.print("ID du chef (optionnel) : ");
        String chiefStr = scanner.nextLine();
        Long chiefId = chiefStr.isEmpty() ? null : Long.parseLong(chiefStr);

        try {
            serviceService.addService(name, deptId, chiefId);
            System.out.println("Service ajouté avec succès.");
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    private void listServices() {
        List<Service> services = serviceService.getAllServices();
        for (Service s : services) {
            System.out.println(s.getId() + " - " + s.getName() + " - Dept: " + s.getDepartment().getName());
        }
    }

    private void manageEmployees() {
        System.out.println("\n=== Gestion des Employés ===");
        System.out.println("1. Ajouter un employé");
        System.out.println("2. Lister les employés");
        System.out.print("Choix : ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1:
                addEmployee();
                break;
            case 2:
                listEmployees();
                break;
            default:
                System.out.println("Choix invalide.");
        }
    }

    private void addEmployee() {
        System.out.print("Numéro d'enregistrement : ");
        String regNum = scanner.nextLine();
        System.out.print("Prénom : ");
        String firstName = scanner.nextLine();
        System.out.print("Nom : ");
        String lastName = scanner.nextLine();
        System.out.print("Email : ");
        String email = scanner.nextLine();
        System.out.print("Genre (M/F) : ");
        String genderStr = scanner.nextLine();
        Gender gender = Gender.valueOf(genderStr.toUpperCase());
        System.out.print("Salaire : ");
        BigDecimal salary = scanner.nextBigDecimal();
        scanner.nextLine();
        System.out.print("ID du service : ");
        Long serviceId = scanner.nextLong();
        scanner.nextLine();
        System.out.print("ID du manager (optionnel) : ");
        String managerStr = scanner.nextLine();
        Long managerId = managerStr.isEmpty() ? null : Long.parseLong(managerStr);

        try {
            employeeService.addEmployee(regNum, firstName, lastName, email, gender, salary, serviceId, managerId);
            System.out.println("Employé ajouté avec succès.");
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    private void listEmployees() {
        List<Employee> employees = employeeService.getAllEmployees();
        for (Employee e : employees) {
            System.out.println(e.getId() + " - " + e.getFirstName() + " " + e.getLastName() + " - Service: " + e.getService().getName());
        }
    }

    private void businessFeatures() {
        System.out.println("\n=== Fonctionnalités Métier ===");
        System.out.println("1. Lister tous les employés avec détails");
        System.out.println("2. Lister les employés d'un service");
        System.out.println("3. Afficher le chef d'un service");
        System.out.println("4. Lister les employés sans manager");
        System.out.println("5. Lister tous les chefs de service");
        System.out.println("6. Lister les employés avec salaire > valeur");
        System.out.println("7. Nombre d'employés par service");
        System.out.println("8. Masse salariale par service");
        System.out.print("Choix : ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1:
                listEmployeesWithDetails();
                break;
            case 2:
                listEmployeesByService();
                break;
            case 3:
                showChiefOfService();
                break;
            case 4:
                listEmployeesWithoutManager();
                break;
            case 5:
                listChiefs();
                break;
            case 6:
                listEmployeesBySalary();
                break;
            case 7:
                countEmployeesByService();
                break;
            case 8:
                sumSalariesByService();
                break;
            default:
                System.out.println("Choix invalide.");
        }
    }

    private void listEmployeesWithDetails() {
        List<Employee> employees = employeeService.getEmployeesWithDetails();
        for (Employee e : employees) {
            System.out.println("ID: " + e.getId() + ", Nom: " + e.getFirstName() + " " + e.getLastName() +
                ", Service: " + e.getService().getName() + ", Dept: " + e.getService().getDepartment().getName() +
                ", Manager: " + (e.getManager() != null ? e.getManager().getFirstName() + " " + e.getManager().getLastName() : "Aucun"));
        }
    }

    private void listEmployeesByService() {
        System.out.print("ID du service : ");
        Long serviceId = scanner.nextLong();
        scanner.nextLine();
        List<Employee> employees = employeeService.getEmployeesByService(serviceId);
        for (Employee e : employees) {
            System.out.println(e.getFirstName() + " " + e.getLastName());
        }
    }

    private void showChiefOfService() {
        System.out.print("ID du service : ");
        Long serviceId = scanner.nextLong();
        scanner.nextLine();
        try {
            Employee chief = serviceService.getChiefOfService(serviceId);
            if (chief != null) {
                System.out.println("Chef: " + chief.getFirstName() + " " + chief.getLastName());
            } else {
                System.out.println("Aucun chef défini.");
            }
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    private void listEmployeesWithoutManager() {
        List<Employee> employees = employeeService.getEmployeesWithoutManager();
        for (Employee e : employees) {
            System.out.println(e.getFirstName() + " " + e.getLastName());
        }
    }

    private void listChiefs() {
        List<Employee> chiefs = employeeService.getChiefs();
        for (Employee e : chiefs) {
            System.out.println(e.getFirstName() + " " + e.getLastName());
        }
    }

    private void listEmployeesBySalary() {
        System.out.print("Salaire minimum : ");
        BigDecimal salary = scanner.nextBigDecimal();
        scanner.nextLine();
        List<Employee> employees = employeeService.getEmployeesBySalaryGreaterThan(salary);
        for (Employee e : employees) {
            System.out.println(e.getFirstName() + " " + e.getLastName() + " - Salaire: " + e.getSalary());
        }
    }

    private void countEmployeesByService() {
        System.out.print("ID du service : ");
        Long serviceId = scanner.nextLong();
        scanner.nextLine();
        Long count = employeeService.countEmployeesByService(serviceId);
        System.out.println("Nombre d'employés : " + count);
    }

    private void sumSalariesByService() {
        System.out.print("ID du service : ");
        Long serviceId = scanner.nextLong();
        scanner.nextLine();
        BigDecimal sum = employeeService.sumSalariesByService(serviceId);
        System.out.println("Masse salariale : " + sum);
    }
}