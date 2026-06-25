package algorithms;

import model.Patient;

/**
 * Merge Sort Algorithm for Sorting Patients.
 *
 * Divide-and-conquer approach: divides array into halves,
 * sorts each half recursively, then merges them.
 *
 * Time Complexity: O(n log n) in all cases (best, average, worst).
 * Space Complexity: O(n) for temporary arrays.
 */
public class MergeSort {

    /** Sorts patients by ID in ascending order. O(n log n). */
    public static void sortById(Patient[] arr, int n) {
        if (arr != null && n > 1) {
            mergeSortById(arr, 0, n - 1);
        }
    }

    private static void mergeSortById(Patient[] arr, int l, int r) {
        if (l < r) {
            int m = (l + r) / 2;
            mergeSortById(arr, l, m);
            mergeSortById(arr, m + 1, r);
            mergeById(arr, l, m, r);
        }
    }

    private static void mergeById(Patient[] arr, int l, int m, int r) {
        int n1 = m - l + 1;
        int n2 = r - m;
        Patient[] L = new Patient[n1];
        Patient[] R = new Patient[n2];
        for (int i = 0; i < n1; i++) L[i] = arr[l + i];
        for (int j = 0; j < n2; j++) R[j] = arr[m + 1 + j];
        int i = 0, j = 0, k = l;
        while (i < n1 && j < n2) {
            if (L[i].getPatientId() <= R[j].getPatientId()) {
                arr[k] = L[i]; i++;
            } else {
                arr[k] = R[j]; j++;
            }
            k++;
        }
        while (i < n1) { arr[k] = L[i]; i++; k++; }
        while (j < n2) { arr[k] = R[j]; j++; k++; }
    }

    /** Sorts patients by Age in ascending order. O(n log n). */
    public static void sortByAge(Patient[] arr, int n) {
        if (arr != null && n > 1) {
            mergeSortByAge(arr, 0, n - 1);
        }
    }

    private static void mergeSortByAge(Patient[] arr, int l, int r) {
        if (l < r) {
            int m = (l + r) / 2;
            mergeSortByAge(arr, l, m);
            mergeSortByAge(arr, m + 1, r);
            mergeByAge(arr, l, m, r);
        }
    }

    private static void mergeByAge(Patient[] arr, int l, int m, int r) {
        int n1 = m - l + 1;
        int n2 = r - m;
        Patient[] L = new Patient[n1];
        Patient[] R = new Patient[n2];
        for (int i = 0; i < n1; i++) L[i] = arr[l + i];
        for (int j = 0; j < n2; j++) R[j] = arr[m + 1 + j];
        int i = 0, j = 0, k = l;
        while (i < n1 && j < n2) {
            if (L[i].getAge() <= R[j].getAge()) {
                arr[k] = L[i]; i++;
            } else {
                arr[k] = R[j]; j++;
            }
            k++;
        }
        while (i < n1) { arr[k] = L[i]; i++; k++; }
        while (j < n2) { arr[k] = R[j]; j++; k++; }
    }
}
