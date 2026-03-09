package com.gestion.view;

import com.gestion.entities.Employee;
import java.util.List;

public class EmployeeView {

    private EmployeeView() {}

    public static void printList(List<Employee> list) {
        if (list.isEmpty()) {
            System.out.println("Aucun employé enregistré.");
            return;
        }
        printSeparator();
        System.out.printf("%-5s %-12s %-22s %-20s %-12s %-20s%n",
                "ID", "MATRICULE", "PRÉNOM NOM", "SERVICE", "SALAIRE", "MANAGER");
        printSeparator();
        list.forEach(e -> {
            String srv     = e.getService() != null ? e.getService().getName() : "-";
            String manager = e.getManager() != null
                    ? e.getManager().getFirstName() + " " + e.getManager().getLastName()
                    : "-";
            System.out.printf("%-5d %-12s %-22s %-20s %-12.2f %-20s%n",
                    e.getId(),
                    e.getRegistrationNumber(),
                    e.getFirstName() + " " + e.getLastName(),
                    srv, e.getSalary(), manager);
        });
        printSeparator();
    }

    public static void printListWithDetails(List<Employee> list) {
        if (list.isEmpty()) {
            System.out.println("Aucun employé enregistré.");
            return;
        }
        printSeparator();
        System.out.printf("%-5s %-22s %-20s %-20s %-12s %-20s%n",
                "ID", "PRÉNOM NOM", "SERVICE", "DÉPARTEMENT", "SALAIRE", "MANAGER");
        printSeparator();
        list.forEach(e -> {
            String srv  = e.getService() != null ? e.getService().getName() : "-";
            String dept = (e.getService() != null && e.getService().getDepartment() != null)
                         ? e.getService().getDepartment().getName() : "-";
            String mgr  = e.getManager() != null
                         ? e.getManager().getFirstName() + " " + e.getManager().getLastName()
                         : "-";
            System.out.printf("%-5d %-22s %-20s %-20s %-12.2f %-20s%n",
                    e.getId(),
                    e.getFirstName() + " " + e.getLastName(),
                    srv, dept, e.getSalary(), mgr);
        });
        printSeparator();
    }

    public static void printSuccess(Employee emp) {
        System.out.println("Employé créé : [" + emp.getId() + "] "
                + emp.getFirstName() + " " + emp.getLastName());
    }

    public static void printMenu() {
        printSeparator();
        System.out.println("  EMPLOYÉS");
        System.out.println("  1. Ajouter un employé");
        System.out.println("  2. Lister tous les employés");
        System.out.println("  0. Retour");
        printSeparator();
        System.out.print("Choix : ");
    }

    public static void printBusinessMenu() {
        printSeparator();
        System.out.println("  FONCTIONNALITÉS MÉTIERS");
        System.out.println("  1. Tous les employés (service, département, manager)");
        System.out.println("  2. Employés d'un service donné");
        System.out.println("  3. Chef d'un service donné");
        System.out.println("  4. Employés sans manager");
        System.out.println("  5. Tous les chefs de service");
        System.out.println("  6. Employés avec salaire > seuil");
        System.out.println("  7. Nombre d'employés par service");
        System.out.println("  8. Masse salariale par service");
        System.out.println("  0. Retour");
        printSeparator();
        System.out.print("Choix : ");
    }

    public static void printCountByService(List<Object[]> rows) {
        printSeparator();
        System.out.printf("%-30s %s%n", "SERVICE", "NB EMPLOYÉS");
        printSeparator();
        rows.forEach(r -> System.out.printf("%-30s %d%n", r[0], r[1]));
        printSeparator();
    }

    public static void printSalaryMass(List<Object[]> rows) {
        printSeparator();
        System.out.printf("%-30s %s%n", "SERVICE", "MASSE SALARIALE");
        printSeparator();
        rows.forEach(r -> System.out.printf("%-30s %.2f%n", r[0], r[1]));
        printSeparator();
    }

    private static void printSeparator() {
        System.out.println("─".repeat(95));
    }
}