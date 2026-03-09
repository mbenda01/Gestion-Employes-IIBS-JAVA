package com.gestion.core;

import com.gestion.core.factory.JPAUtil;
import jakarta.persistence.EntityManager;
public class DataInitializer {

    private DataInitializer() {}

    public static void init() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            Long count = em.createQuery(
                "SELECT COUNT(d) FROM Department d", Long.class)
                .getSingleResult();

            if (count > 0) {
                System.out.println("Données deja presentes, initialisation ignorée.");
                return;
            }

            System.out.println("Initialisation des donnees...");

            em.getTransaction().begin();

            em.createNativeQuery(
                "INSERT INTO departments (name, location) VALUES " +
                "('Informatique', 'Dakar')," +
                "('Ressources Humaines', 'Dakar')," +
                "('Finance', 'Abidjan')"
            ).executeUpdate();

            em.createNativeQuery(
                "INSERT INTO services (name, budget, department_id) VALUES " +
                "('Développement', 5000000, 1)," +
                "('Infrastructure', 3000000, 1)," +
                "('Recrutement', 2000000, 2)," +
                "('Comptabilité', 4000000, 3)"
            ).executeUpdate();

            em.createNativeQuery(
                "INSERT INTO employees (registration_number, first_name, last_name, gender, birth_date, hire_date, salary, email, phone, position, service_id) VALUES " +
                "('EMP001', 'Amadou', 'Diallo', 'M', '1990-05-15', '2020-01-10', 800000, 'amadou.diallo@iibs.sn', '771234567', 'Développeur', 1)," +
                "('EMP002', 'Fatou', 'Ndiaye', 'F', '1992-08-20', '2019-03-15', 950000, 'fatou.ndiaye@iibs.sn', '772345678', 'Chef de projet', 1)," +
                "('EMP003', 'Moussa', 'Sow', 'M', '1988-11-10', '2018-06-01', 700000, 'moussa.sow@iibs.sn', '773456789', 'Technicien', 2)," +
                "('EMP004', 'Aissatou', 'Ba', 'F', '1995-03-25', '2021-09-01', 600000, 'aissatou.ba@iibs.sn', '774567890', 'Chargée RH', 3)," +
                "('EMP005', 'Ibrahima', 'Fall', 'M', '1985-07-30', '2017-01-15', 1200000, 'ibrahima.fall@iibs.sn', '775678901', 'Directeur Financier', 4)"
            ).executeUpdate();

            em.createNativeQuery("UPDATE employees SET manager_id = 2 WHERE id = 1").executeUpdate();
            em.createNativeQuery("UPDATE employees SET manager_id = 2 WHERE id = 3").executeUpdate();
            em.createNativeQuery("UPDATE services SET chief_id = 2 WHERE id = 1").executeUpdate();
            em.createNativeQuery("UPDATE services SET chief_id = 3 WHERE id = 2").executeUpdate();
            em.createNativeQuery("UPDATE services SET chief_id = 4 WHERE id = 3").executeUpdate();
            em.createNativeQuery("UPDATE services SET chief_id = 5 WHERE id = 4").executeUpdate();

            em.getTransaction().commit();
            System.out.println("Données de test insérées avec succes.");

        } catch (Exception e) {
            em.getTransaction().rollback();
            System.err.println("Erreur initialisation donnees : " + e.getMessage());
        } finally {
            em.close();
        }
    }
}