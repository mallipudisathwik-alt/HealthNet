package model;

public class EmergencyPatient {
    private String name;
    private int severity; // 4=Critical, 3=High, 2=Medium, 1=Low
    private String condition;

    public EmergencyPatient() {}

    public EmergencyPatient(String name, int severity, String condition) {
        this.name = name;
        this.severity = severity;
        this.condition = condition;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getSeverity() { return severity; }
    public void setSeverity(int severity) { this.severity = severity; }
    public String getCondition() { return condition; }
    public void setCondition(String condition) { this.condition = condition; }

    public String getSeverityLabel() {
        switch (severity) {
            case 4: return "CRITICAL";
            case 3: return "HIGH";
            case 2: return "MEDIUM";
            case 1: return "LOW";
            default: return "UNKNOWN";
        }
    }

    @Override
    public String toString() {
        return String.format("EmergencyPatient[Name=%s, Severity=%s, Condition=%s]",
                name, getSeverityLabel(), condition);
    }
}
