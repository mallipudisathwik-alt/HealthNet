package algorithms;

import model.Appointment;

/**
 * Activity Selection Algorithm - Greedy Approach.
 *
 * Finds the maximum number of non-overlapping appointments.
 *
 * Time Complexity: O(n log n) for sorting, O(n) for selection.
 */
public class ActivitySelection {

    /**
     * Selects maximum non-overlapping appointments.
     * Appointments are sorted by endTime, then greedily selected.
     */
    public static Appointment[] findMaxAppointments(Appointment[] apps, int count) {
        if (apps == null || count == 0) return new Appointment[0];

        // Sort by end time using simple insertion sort (O(n^2)) to avoid Collections
        // For larger data, MergeSort could be used, but n is small here.
        for (int i = 0; i < count - 1; i++) {
            for (int j = 0; j < count - 1 - i; j++) {
                if (apps[j].getEndTime() > apps[j + 1].getEndTime()) {
                    Appointment t = apps[j]; apps[j] = apps[j + 1]; apps[j + 1] = t;
                }
            }
        }

        // Greedy selection
        Appointment[] temp = new Appointment[count];
        int selected = 0;
        temp[selected++] = apps[0];
        int lastFinish = apps[0].getEndTime();

        for (int i = 1; i < count; i++) {
            if (apps[i].getStartTime() >= lastFinish) {
                temp[selected++] = apps[i];
                lastFinish = apps[i].getEndTime();
            }
        }

        Appointment[] result = new Appointment[selected];
        for (int i = 0; i < selected; i++) result[i] = temp[i];
        return result;
    }

    /**
     * Detects scheduling conflicts among appointments.
     * Two appointments conflict if their time intervals overlap.
     */
    public static String[] detectConflicts(Appointment[] apps, int count) {
        String[] temp = new String[count * count];
        int conflictCount = 0;
        for (int i = 0; i < count; i++) {
            for (int j = i + 1; j < count; j++) {
                Appointment a = apps[i];
                Appointment b = apps[j];
                if (a.getStartTime() < b.getEndTime() && b.getStartTime() < a.getEndTime()) {
                    temp[conflictCount++] = "Conflict: " + a.getPatientName()
                            + "(" + a.getStartTime() + "-" + a.getEndTime()
                            + ") vs " + b.getPatientName()
                            + "(" + b.getStartTime() + "-" + b.getEndTime() + ")";
                }
            }
        }
        String[] result = new String[conflictCount];
        for (int i = 0; i < conflictCount; i++) result[i] = temp[i];
        return result;
    }
}
