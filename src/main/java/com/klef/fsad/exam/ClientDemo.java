package com.klef.fsad.exam;  // Fixed package name (was klet, now klef)

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.Date;
import java.util.List;

public class ClientDemo {
    public static void main(String[] args) {
        // I. Insert records using persistent objects
        insertShipmentRecords();

        // Display all records after insertion
        System.out.println("\n--- All Shipments After Insertion ---");
        displayAllShipments();

        // II. Delete record based on ID using HQL with named parameter
        int deleteId = 2; // Example: delete shipment with ID = 2
        deleteShipmentById(deleteId);

        // Display all records after deletion
        System.out.println("\n--- All Shipments After Deletion ---");
        displayAllShipments();

        // Close the session factory
        HibernateUtil.shutdown();
    }
    
    // Method to insert shipment records
    private static void insertShipmentRecords() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        
        try {
            transaction = session.beginTransaction();
            
            // Create shipment objects
            Shipment shipment1 = new Shipment("Electronics Shipment", new Date(), "In Transit");
            Shipment shipment2 = new Shipment("Furniture Delivery", new Date(), "Processing");
            Shipment shipment3 = new Shipment("Medical Supplies", new Date(), "Delivered");
            
            // Save the objects (persistent objects)
            session.save(shipment1);
            session.save(shipment2);
            session.save(shipment3);
            
            transaction.commit();
            System.out.println("Records inserted successfully!");
            
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
    
    // Method to delete shipment by ID using HQL with named parameter
    private static void deleteShipmentById(int shipmentId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        
        try {
            transaction = session.beginTransaction();
            
            // HQL delete query with named parameter
            String hql = "DELETE FROM Shipment WHERE id = :shipmentId";
            Query query = session.createQuery(hql);
            query.setParameter("shipmentId", shipmentId);
            
            int result = query.executeUpdate();
            
            transaction.commit();
            System.out.println("Rows affected: " + result + " (Shipment with ID " + shipmentId + " deleted)");
            
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
    
    // Helper method to display all shipments
    private static void displayAllShipments() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        
        try {
            List<Shipment> shipments = session.createQuery("FROM Shipment", Shipment.class).list();
            
            if (shipments.isEmpty()) {
                System.out.println("No shipments found.");
            } else {
                for (Shipment shipment : shipments) {
                    System.out.println(shipment);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
}