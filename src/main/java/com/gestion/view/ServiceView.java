package com.gestion.view;

import com.gestion.entities.Service;
import java.util.List;

public class ServiceView {
    private ServiceView() {}

    public static void printList(List<Service> list) {
        if (list.isEmpty()) {
            System.out.println("Aucun service enregistre.");
            return;
        }
        printSeparator();
        System.out.printf("%-5s %-25s %-12s %-20s %-20s%n",
                "ID", "NOM", "BUDGET", "DÉPARTEMENT", "CHEF");
        printSeparator();
        list.forEach(s -> {
            String dept  = s.getDepartment() != null ? s.getDepartment().getName() : "-";
            String chief = s.getChief() != null
                    ? s.getChief().getFirstName() + " " + s.getChief().getLastName()
                    : "-";
            System.out.printf("%-5d %-25s %-12.2f %-20s %-20s%n",
                    s.getId(), s.getName(), s.getBudget(), dept, chief);
        });
        printSeparator();
    }

    public static void printSuccess(Service service) {
        System.out.println("Service cree : [" + service.getId() + "] " + service.getName());
    }

    public static void printMenu() {
        printSeparator();
        System.out.println("  SERVICES");
        System.out.println("  1. Ajouter un service");
        System.out.println("  2. Lister tous les services");
        System.out.println("  3. Affecter un chef à un service");
        System.out.println("  0. Retour");
        printSeparator();
        System.out.print("Choix : ");
    }

    private static void printSeparator() {
        System.out.println("─".repeat(90));
    }
}