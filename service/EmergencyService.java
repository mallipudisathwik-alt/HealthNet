package service;

import datastructures.MaxHeap;
import db.DatabaseManager;
import model.EmergencyPatient;

public class EmergencyService {
    private MaxHeap heap;
    private DatabaseManager db;

    public EmergencyService(DatabaseManager db) {
        this.heap = new MaxHeap(50);
        this.db = db;

        if (db != null && db.isConnected()) {
            try {
                if (db.hasEmergencyPatients()) {
                    EmergencyPatient[] arr = db.loadAllEmergencyPatients();
                    for (EmergencyPatient ep : arr) {
                        heap.insert(ep);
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
        EmergencyPatient[] seeds = {
            new EmergencyPatient("Lohith", 4, "Heart Attack"),
            new EmergencyPatient("Praneeth", 2, "Fracture"),
            new EmergencyPatient("Sathwik", 3, "Severe Burn"),
            new EmergencyPatient("Rushil", 1, "Mild Fever")
        };
        for (EmergencyPatient ep : seeds) {
            heap.insert(ep);
            if (db != null && db.isConnected()) {
                try { db.insertEmergencyPatient(ep); }
                catch (Exception e) { /* skip */ }
            }
        }
    }

    public String addEmergency(String name, int severity, String condition) {
        if (severity < 1) severity = 1;
        if (severity > 4) severity = 4;
        EmergencyPatient ep = new EmergencyPatient(name, severity, condition);
        heap.insert(ep);
        if (db != null && db.isConnected()) {
            try { db.insertEmergencyPatient(ep); }
            catch (Exception e) { return "Added (DB error: " + e.getMessage() + ")"; }
        }
        return "Added to emergency queue: " + ep.toString();
    }

    public String serveNext() {
        EmergencyPatient ep = heap.extractMax();
        if (ep == null) return "No patients in the queue.";
        if (db != null && db.isConnected()) {
            try { db.deleteEmergencyPatient(ep.getName(), ep.getSeverity(), ep.getCondition()); }
            catch (Exception e) { /* skip */ }
        }
        return "Now treating: " + ep.toString();
    }

    public String displayQueue() {
        StringBuilder sb = new StringBuilder();
        sb.append("Queue Size: ").append(heap.getSize()).append("\n");
        if (heap.isEmpty()) {
            sb.append("Queue is empty.\n");
        } else {
            sb.append("Patients in queue (highest priority first):\n");
            sb.append(heap.display());
        }
        return sb.toString();
    }
}
