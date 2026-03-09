package com.gestion;

import com.gestion.console.MainConsole;
import com.gestion.core.DataInitializer;
import com.gestion.core.factory.JPAUtil;

public class Main {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║   APPLICATION DE GESTION DES EMPLOYÉS        ║");
        System.out.println("╚══════════════════════════════════════════════╝");
        System.out.println("Connexion à la base de donnees...");

        try {
            JPAUtil.getEntityManager().close();
            System.out.println("Connexion etablie.\n");

            DataInitializer.init();

            new MainConsole().run();

        } catch (Exception e) {
            System.err.println("Impossible de se connecter a la base de donnees.");
            System.err.println("  Verifiez que Docker est lance : docker-compose up -d");
            System.err.println("  Detail : " + e.getMessage());
        } finally {
            JPAUtil.close();
        }
    }
}