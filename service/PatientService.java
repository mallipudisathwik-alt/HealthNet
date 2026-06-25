package service;

import datastructures.BST;
import db.DatabaseManager;
import model.Patient;

public class PatientService {
    private BST bst;
    private int nextId;
    private DatabaseManager db;

    public PatientService(DatabaseManager db) {
        this.bst = new BST();
        this.db = db;
        this.nextId = 101;

        if (db != null && db.isConnected()) {
            try {
                if (db.hasPatients()) {
                    Patient[] arr = db.loadAllPatients();
                    for (Patient p : arr) {
                        bst.insert(p);
                        if (p.getPatientId() >= nextId) nextId = p.getPatientId() + 1;
                    }
                    return;
                }
            } catch (Exception e) {
                System.out.println("DB load error: " + e.getMessage());
            }
        }
        loadSeedData();
    }

    private void loadSeedData() {
        Patient[] seeds = {
            new Patient(101, "Lohith", 34, "M", "O+", "Fever"),
            new Patient(102, "Praneeth", 45, "M", "A+", "Diabetes"),
            new Patient(103, "Sathwik", 22, "M", "B+", "Fracture"),
            new Patient(104, "Rushil", 55, "M", "AB+", "Heart Disease"),
            new Patient(105, "Lohith", 28, "M", "O-", "Asthma")
        };
        for (Patient p : seeds) {
            bst.insert(p);
            if (db != null && db.isConnected()) {
                try { db.insertPatient(p); }
                catch (Exception e) { /* skip */ }
            }
        }
        nextId = 106;
    }

    public String addPatient(String name, int age, String gender, String blood, String disease) {
        Patient p = new Patient(nextId++, name, age, gender, blood, disease);
        bst.insert(p);
        if (db != null && db.isConnected()) {
            try { db.insertPatient(p); }
            catch (Exception e) { return "Patient added (DB error: " + e.getMessage() + ")"; }
        }
        return "Patient added successfully: " + p.toString();
    }

    public String searchPatient(int id) {
        Patient p = bst.search(id);
        if (p != null) return "Patient found: " + p.toString();
        return "Patient with ID " + id + " not found.";
    }

    public String deletePatient(int id) {
        Patient p = bst.search(id);
        if (p == null) return "Patient with ID " + id + " not found. Deletion failed.";
        bst.delete(id);
        if (db != null && db.isConnected()) {
            try { db.deletePatient(id); }
            catch (Exception e) { return "Patient deleted (DB error: " + e.getMessage() + ")"; }
        }
        return "Patient with ID " + id + " deleted successfully.";
    }

    public String displayAllPatients() {
        String data = bst.inorder();
        if (data.isEmpty()) return "No patients in the system.";
        return "Total Patients: " + bst.countNodes() + "\n" + data;
    }

    public Patient[] getAllPatients() { return bst.getAllPatients(); }
    public BST getBST() { return bst; }
}
