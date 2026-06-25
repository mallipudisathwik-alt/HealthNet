package model;

public class Appointment {
    private int id;
    private String patientName;
    private String doctorName;
    private int startTime;
    private int endTime;

    public Appointment() {}

    public Appointment(int id, String patientName, String doctorName, int startTime, int endTime) {
        this.id = id;
        this.patientName = patientName;
        this.doctorName = doctorName;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }
    public String getDoctorName() { return doctorName; }
    public void setDoctorName(String doctorName) { this.doctorName = doctorName; }
    public int getStartTime() { return startTime; }
    public void setStartTime(int startTime) { this.startTime = startTime; }
    public int getEndTime() { return endTime; }
    public void setEndTime(int endTime) { this.endTime = endTime; }

    @Override
    public String toString() {
        return String.format("Appointment[ID=%d, Patient=%s, Doctor=%s, %02d:00-%02d:00]",
                id, patientName, doctorName, startTime, endTime);
    }
}
