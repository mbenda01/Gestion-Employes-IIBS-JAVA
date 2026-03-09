package com.gestion.console;

import com.gestion.core.factory.ServiceFactory;
import com.gestion.entities.Department;
import com.gestion.entities.Employee;
import com.gestion.entities.Service;
import com.gestion.services.DepartmentService;
import com.gestion.services.EmployeeService;
import com.gestion.services.ServiceMetierService;
import com.gestion.view.DepartmentView;
import com.gestion.view.EmployeeView;
import com.gestion.view.ServiceView;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class MainConsole {

    private static final Scanner scanner = new Scanner(System.in);
    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private final DepartmentService    deptService;
    private final ServiceMetierService serviceMetier;
    private final EmployeeService      employeeService;

    public MainConsole() {
        this.deptService     = ServiceFactory.departmentService();
        this.serviceMetier   = ServiceFactory.serviceMetierService();
        this.employeeService = ServiceFactory.employeeService();
    }

    public void run() {
        boolean running = true;
        while (running) {
            printMainMenu();
            switch (readInt()) {
                case 1 -> menuDepartments();
                case 2 -> menuServices();
                case 3 -> menuEmployees();
                case 4 -> menuBusiness();
                case 0 -> running = false;
                default -> System.out.println("Choix invalide.");
            }
        }
        System.out.println("\nAu revoir !");
    }

    private void printMainMenu() {
        System.out.println("─".repeat(60));
        System.out.println("       GESTION DES EMPLOYES — MENU PRINCIPAL");
        System.out.println("─".repeat(60));
        System.out.println("  1. Gestion des Départements");
        System.out.println("  2. Gestion des Services");
        System.out.println("  3. Gestion des Employés");
        System.out.println("  4. Fonctionnalités Métiers");
        System.out.println("  0. Quitter");
        System.out.println("─".repeat(60));
        System.out.print("Votre choix : ");
    }

    private void menuDepartments() {
        boolean back = false;
        while (!back) {
            DepartmentView.printMenu();
            switch (readInt()) {
                case 1 -> addDepartment();
                case 2 -> DepartmentView.printList(deptService.getAllDepartments());
                case 0 -> back = true;
                default -> System.out.println("Choix invalide.");
            }
        }
    }

    private void addDepartment() {
        System.out.print("Nom du département : ");
        String name = scanner.nextLine().trim();
        System.out.print("Localisation : ");
        String location = scanner.nextLine().trim();
        try {
            Department dept = deptService.createDepartment(name, location);
            DepartmentView.printSuccess(dept);
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    private void menuServices() {
        boolean back = false;
        while (!back) {
            ServiceView.printMenu();
            switch (readInt()) {
                case 1 -> addService();
                case 2 -> ServiceView.printList(serviceMetier.getAllServices());
                case 3 -> assignChief();
                case 0 -> back = true;
                default -> System.out.println("Choix invalide.");
            }
        }
    }

    private void addService() {
        System.out.print("Nom du service : ");
        String name = scanner.nextLine().trim();
        System.out.print("Budget : ");
        BigDecimal budget = readBigDecimal();

        DepartmentView.printList(deptService.getAllDepartments());
        System.out.print("ID du département : ");
        Long deptId = readLong();

        System.out.print("ID du chef (laisser vide si aucun) : ");
        String chiefInput = scanner.nextLine().trim();
        Long chiefId = chiefInput.isEmpty() ? null : Long.parseLong(chiefInput);

        try {
            Service s = serviceMetier.createService(name, budget, deptId, chiefId);
            ServiceView.printSuccess(s);
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    private void assignChief() {
        ServiceView.printList(serviceMetier.getAllServices());
        System.out.print("ID du service : ");
        Long serviceId = readLong();
        System.out.print("ID de l'employé chef : ");
        Long chiefId = readLong();
        try {
            serviceMetier.assignChief(serviceId, chiefId);
            System.out.println("Chef affecté avec succès.");
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    private void menuEmployees() {
        boolean back = false;
        while (!back) {
            EmployeeView.printMenu();
            switch (readInt()) {
                case 1 -> addEmployee();
                case 2 -> EmployeeView.printList(employeeService.getAllWithDetails());
                case 0 -> back = true;
                default -> System.out.println("Choix invalide.");
            }
        }
    }

    private void addEmployee() {
        System.out.print("Matricule : ");
        String mat = scanner.nextLine().trim();
        System.out.print("Prénom : ");
        String fn = scanner.nextLine().trim();
        System.out.print("Nom : ");
        String ln = scanner.nextLine().trim();
        System.out.print("Genre (M / F / AUTRE) : ");
        String gender = scanner.nextLine().trim();

        System.out.print("Date de naissance (dd/MM/yyyy, vide si inconnu) : ");
        String bdStr = scanner.nextLine().trim();
        LocalDate birthDate = bdStr.isEmpty() ? null : parseDate(bdStr);

        System.out.print("Date d'embauche (dd/MM/yyyy) : ");
        LocalDate hireDate = parseDate(scanner.nextLine().trim());

        System.out.print("Salaire : ");
        BigDecimal salary = readBigDecimal();
        System.out.print("Email : ");
        String email = scanner.nextLine().trim();
        System.out.print("Téléphone (vide si inconnu) : ");
        String phone = scanner.nextLine().trim();
        System.out.print("Poste : ");
        String position = scanner.nextLine().trim();

        ServiceView.printList(serviceMetier.getAllServices());
        System.out.print("ID du service : ");
        Long serviceId = readLong();

        System.out.print("ID du manager (vide si aucun) : ");
        String managerInput = scanner.nextLine().trim();
        Long managerId = managerInput.isEmpty() ? null : Long.parseLong(managerInput);

        try {
            Employee emp = employeeService.createEmployee(
                mat, fn, ln, gender, birthDate, hireDate,
                salary, email,
                phone.isEmpty() ? null : phone,
                position.isEmpty() ? null : position,
                serviceId, managerId
            );
            EmployeeView.printSuccess(emp);
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    private void menuBusiness() {
        boolean back = false;
        while (!back) {
            EmployeeView.printBusinessMenu();
            switch (readInt()) {
                case 1 -> EmployeeView.printListWithDetails(employeeService.getAllWithDetails());
                case 2 -> employeesByService();
                case 3 -> chiefOfService();
                case 4 -> EmployeeView.printList(employeeService.getWithoutManager());
                case 5 -> EmployeeView.printList(employeeService.getAllChiefs());
                case 6 -> employeesBySalary();
                case 7 -> EmployeeView.printCountByService(employeeService.countByService());
                case 8 -> EmployeeView.printSalaryMass(employeeService.salaryMassByService());
                case 0 -> back = true;
                default -> System.out.println("Choix invalide.");
            }
        }
    }

    private void employeesByService() {
        ServiceView.printList(serviceMetier.getAllServices());
        System.out.print("ID du service : ");
        Long id = readLong();
        try {
            EmployeeView.printList(employeeService.getByService(id));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private void chiefOfService() {
        ServiceView.printList(serviceMetier.getAllServices());
        System.out.print("ID du service : ");
        Long id = readLong();
        try {
            Optional<Employee> chief = serviceMetier.getChiefOfService(id);
            if (chief.isPresent()) {
                Employee c = chief.get();
                System.out.println("Chef : " + c.getFirstName() + " " + c.getLastName()
                        + " [" + c.getRegistrationNumber() + "]");
            } else {
                System.out.println("Ce service n'a pas de chef assigné.");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private void employeesBySalary() {
        System.out.print("Seuil salarial : ");
        BigDecimal threshold = readBigDecimal();
        try {
            EmployeeView.printList(employeeService.getBySalaryGreaterThan(threshold));
        } catch (Exception e) {
            System.out.println("✘ " + e.getMessage());
        }
    }

    private int readInt() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private Long readLong() {
        try {
            return Long.parseLong(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Entree invalide, 0 utilisé.");
            return 0L;
        }
    }

    private BigDecimal readBigDecimal() {
        while (true) {
            try {
                return new BigDecimal(scanner.nextLine().trim().replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.print("Valeur numerique requise, reessayez : ");
            }
        }
    }

    private LocalDate parseDate(String str) {
        try {
            return LocalDate.parse(str, DATE_FMT);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Format de date invalide (attendu dd/MM/yyyy) : " + str);
        }
    }
}