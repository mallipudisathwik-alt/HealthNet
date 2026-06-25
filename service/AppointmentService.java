package service;

import algorithms.ActivitySelection;
import db.DatabaseManager;
import model.Appointment;

public class AppointmentService {
    private Appointment[] appointments;
    private int count;
    private int nextId;
    private DatabaseManager db;

    public AppointmentService(DatabaseManager db) {
        this.appointments = new Appointment[100];
        this.count = 0;
        this.nextId = 1;
        this.db = db;

        if (db != null && db.isConnected()) {
            try {
                if (db.hasAppointments()) {
                    Appointment[] arr = db.loadAllAppointments();
                    for (Appointment a : arr) {
                        if (count < appointments.length) appointments[count++] = a;
                        if (a.getId() >= nextId) nextId = a.getId() + 1;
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
        addAppointment("Lohith", "Dr. Smith", 9, 10);
        addAppointment("Praneeth", "Dr. Patel", 10, 11);
        addAppointment("Sathwik", "Dr. Smith", 11, 12);
        addAppointment("Rushil", "Dr. Lee", 14, 15);
        addAppointment("Lohith", "Dr. Patel", 15, 16);
    }

    public String addAppointment(String patientName, String doctorName, int start, int end) {
        if (count >= appointments.length) return "Appointment list is full.";
        Appointment a = new Appointment(nextId++, patientName, doctorName, start, end);
        appointments[count++] = a;
        if (db != null && db.isConnected()) {
            try { db.insertAppointment(a); }
            catch (Exception e) { return "Appointment added (DB error: " + e.getMessage() + ")"; }
        }
        return "Appointment added: " + a.toString();
    }

    public String displayAll() {
        if (count == 0) return "No appointments scheduled.";
        StringBuilder sb = new StringBuilder();
        sb.append("Total Appointments: ").append(count).append("\n");
        for (int i = 0; i < count; i++) {
            sb.append(appointments[i].toString()).append("\n");
        }
        return sb.toString();
    }

    public String scheduleMaxAppointments() {
        if (count == 0) return "No appointments to schedule.";
        Appointment[] copy = new Appointment[count];
        for (int i = 0; i < count; i++) copy[i] = appointments[i];
        Appointment[] selected = ActivitySelection.findMaxAppointments(copy, count);
        StringBuilder sb = new StringBuilder();
        sb.append("Maximum non-overlapping appointments: ").append(selected.length).append("\n");
        for (Appointment a : selected) {
            sb.append("  ").append(a.toString()).append("\n");
        }
        return sb.toString();
    }

    public String detectConflicts() {
        if (count == 0) return "No appointments to check.";
        String[] conflicts = ActivitySelection.detectConflicts(appointments, count);
        StringBuilder sb = new StringBuilder();
        if (conflicts.length == 0) {
            sb.append("No scheduling conflicts found.\n");
        } else {
            sb.append("Scheduling Conflicts Detected: ").append(conflicts.length).append("\n");
            for (String c : conflicts) {
                sb.append("  ").append(c).append("\n");
            }
        }
        return sb.toString();
    }
}
