package com.gestion.view;

import com.gestion.entities.Department;
import java.util.List;

public class DepartmentView {

    private DepartmentView() {}

    public static void printList(List<Department> list) {
        if (list.isEmpty()) {
            System.out.println("Aucun département enregistré.");
            return;
        }
        printSeparator();
        System.out.printf("%-5s %-30s %-20s%n", "ID", "NOM", "LOCALISATION");
        printSeparator();
        list.forEach(d ->
            System.out.printf("%-5d %-30s %-20s%n",
                d.getId(), d.getName(), d.getLocation())
        );
        printSeparator();
    }

    public static void printSuccess(Department dept) {
        System.out.println("Département créé : [" + dept.getId() + "] " + dept.getName());
    }

    public static void printMenu() {
        printSeparator();
        System.out.println("  DÉPARTEMENTS");
        System.out.println("  1. Ajouter un département");
        System.out.println("  2. Lister tous les départements");
        System.out.println("  0. Retour");
        printSeparator();
        System.out.print("Choix : ");
    }

    private static void printSeparator() {
        System.out.println("─".repeat(60));
    }
}