package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo {

    // ------------------- Session Factory (shared) -------------------

    private static SessionFactory buildSessionFactory() {
        return new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Inventory.class)
                .buildSessionFactory();
    }

    // ------------------- I. Insert Operation -------------------

    public static void insertInventory(SessionFactory factory) {
        Session session = factory.openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            // Create a new Inventory record
            Inventory item = new Inventory(
                    "Laptop",
                    "Dell Inspiron 15 Laptop",
                    new Date(),
                    "Available",
                    10,
                    55000.00
            );

            session.save(item);   // persist (INSERT)
            tx.commit();

            System.out.println("=== INSERT SUCCESS ===");
            System.out.println("Saved: " + item);

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("Insert failed: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    // ------------------- II. Delete Operation -------------------

    public static void deleteInventory(SessionFactory factory, int id) {
        Session session = factory.openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            // Load the object by ID and delete
            Inventory item = session.get(Inventory.class, id);

            if (item != null) {
                session.delete(item);
                tx.commit();
                System.out.println("=== DELETE SUCCESS ===");
                System.out.println("Deleted record with ID: " + id);
            } else {
                System.out.println("No record found with ID: " + id);
                tx.rollback();
            }

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("Delete failed: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    // ------------------- Main Method -------------------

    public static void main(String[] args) {

        SessionFactory factory = buildSessionFactory();

        System.out.println("========================================");
        System.out.println("  Hibernate Inventory Demo");
        System.out.println("========================================");

        // --- I. Insert a new record ---
        insertInventory(factory);

        // --- II. Delete record by ID (delete the one just inserted, ID=1) ---
        // Change the ID below as needed after checking your DB
        deleteInventory(factory, 1);

        factory.close();
        System.out.println("========================================");
        System.out.println("  Demo Completed.");
        System.out.println("========================================");
    }
}
