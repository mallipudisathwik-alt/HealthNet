package db;

import java.sql.*;
import model.*;

public class DatabaseManager {
    private static final String URL = "jdbc:postgresql://localhost:5432/healthnet";
    private static final String USER = "postgres";
    private static final String PASSWORD = "admin123";

    private Connection conn;

    public DatabaseManager() {
        conn = null;
    }

    public void connect() throws SQLException {
        conn = DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public void disconnect() {
        try {
            if (conn != null && !conn.isClosed()) conn.close();
        } catch (SQLException e) {
            System.out.println("Error closing connection: " + e.getMessage());
        }
    }

    public boolean isConnected() {
        try { return conn != null && !conn.isClosed(); }
        catch (SQLException e) { return false; }
    }

    public void createTables() throws SQLException {
        Statement stmt = conn.createStatement();
        stmt.execute("CREATE TABLE IF NOT EXISTS patients ("
                + "patient_id INT PRIMARY KEY, "
                + "patient_name VARCHAR(100), "
                + "age INT, "
                + "gender VARCHAR(10), "
                + "blood_group VARCHAR(10), "
                + "disease VARCHAR(100))");
        stmt.execute("CREATE TABLE IF NOT EXISTS appointments ("
                + "id INT PRIMARY KEY, "
                + "patient_name VARCHAR(100), "
                + "doctor_name VARCHAR(100), "
                + "start_time INT, "
                + "end_time INT)");
        stmt.execute("CREATE TABLE IF NOT EXISTS emergency_patients ("
                + "id SERIAL PRIMARY KEY, "
                + "name VARCHAR(100), "
                + "severity INT, "
                + "condition VARCHAR(100))");
        stmt.close();
    }

    // ==================== PATIENTS ====================

    public boolean hasPatients() throws SQLException {
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM patients");
        rs.next();
        boolean has = rs.getInt(1) > 0;
        rs.close(); stmt.close();
        return has;
    }

    public Patient[] loadAllPatients() throws SQLException {
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT * FROM patients ORDER BY patient_id");
        java.util.List<Patient> list = new java.util.ArrayList<>();
        while (rs.next()) {
            list.add(new Patient(rs.getInt("patient_id"), rs.getString("patient_name"),
                    rs.getInt("age"), rs.getString("gender"), rs.getString("blood_group"),
                    rs.getString("disease")));
        }
        rs.close(); stmt.close();
        return list.toArray(new Patient[0]);
    }

    public void insertPatient(Patient p) throws SQLException {
        PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO patients VALUES (?,?,?,?,?,?)");
        ps.setInt(1, p.getPatientId());
        ps.setString(2, p.getPatientName());
        ps.setInt(3, p.getAge());
        ps.setString(4, p.getGender());
        ps.setString(5, p.getBloodGroup());
        ps.setString(6, p.getDisease());
        ps.executeUpdate();
        ps.close();
    }

    public void deletePatient(int id) throws SQLException {
        PreparedStatement ps = conn.prepareStatement("DELETE FROM patients WHERE patient_id=?");
        ps.setInt(1, id);
        ps.executeUpdate();
        ps.close();
    }

    // ==================== APPOINTMENTS ====================

    public boolean hasAppointments() throws SQLException {
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM appointments");
        rs.next();
        boolean has = rs.getInt(1) > 0;
        rs.close(); stmt.close();
        return has;
    }

    public Appointment[] loadAllAppointments() throws SQLException {
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT * FROM appointments ORDER BY id");
        java.util.List<Appointment> list = new java.util.ArrayList<>();
        while (rs.next()) {
            list.add(new Appointment(rs.getInt("id"), rs.getString("patient_name"),
                    rs.getString("doctor_name"), rs.getInt("start_time"), rs.getInt("end_time")));
        }
        rs.close(); stmt.close();
        return list.toArray(new Appointment[0]);
    }

    public void insertAppointment(Appointment a) throws SQLException {
        PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO appointments VALUES (?,?,?,?,?)");
        ps.setInt(1, a.getId());
        ps.setString(2, a.getPatientName());
        ps.setString(3, a.getDoctorName());
        ps.setInt(4, a.getStartTime());
        ps.setInt(5, a.getEndTime());
        ps.executeUpdate();
        ps.close();
    }

    // ==================== EMERGENCY PATIENTS ====================

    public boolean hasEmergencyPatients() throws SQLException {
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM emergency_patients");
        rs.next();
        boolean has = rs.getInt(1) > 0;
        rs.close(); stmt.close();
        return has;
    }

    public EmergencyPatient[] loadAllEmergencyPatients() throws SQLException {
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT * FROM emergency_patients ORDER BY severity DESC");
        java.util.List<EmergencyPatient> list = new java.util.ArrayList<>();
        while (rs.next()) {
            list.add(new EmergencyPatient(rs.getString("name"), rs.getInt("severity"),
                    rs.getString("condition")));
        }
        rs.close(); stmt.close();
        return list.toArray(new EmergencyPatient[0]);
    }

    public void insertEmergencyPatient(EmergencyPatient ep) throws SQLException {
        PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO emergency_patients (name, severity, condition) VALUES (?,?,?)");
        ps.setString(1, ep.getName());
        ps.setInt(2, ep.getSeverity());
        ps.setString(3, ep.getCondition());
        ps.executeUpdate();
        ps.close();
    }

    public void deleteEmergencyPatient(String name, int severity, String condition) throws SQLException {
        PreparedStatement ps = conn.prepareStatement(
                "DELETE FROM emergency_patients WHERE name=? AND severity=? AND condition=? LIMIT 1");
        ps.setString(1, name);
        ps.setInt(2, severity);
        ps.setString(3, condition);
        ps.executeUpdate();
        ps.close();
    }
}
