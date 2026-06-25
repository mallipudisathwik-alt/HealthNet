package datastructures;

import model.EmergencyPatient;

/**
 * Max Heap - Priority Queue for Emergency Triage.
 *
 * Operations:
 * - insert (heapifyUp): O(log n)
 * - extractMax (heapifyDown): O(log n)
 * - display: O(n)
 *
 * Higher severity = higher priority.
 */
public class MaxHeap {
    private EmergencyPatient[] heap;
    private int size;
    private int capacity;

    public MaxHeap(int capacity) {
        this.capacity = capacity;
        this.size = 0;
        this.heap = new EmergencyPatient[capacity];
    }

    private int parent(int i) { return (i - 1) / 2; }
    private int leftChild(int i) { return 2 * i + 1; }
    private int rightChild(int i) { return 2 * i + 2; }

    private void swap(int i, int j) {
        EmergencyPatient t = heap[i]; heap[i] = heap[j]; heap[j] = t;
    }

    /** Inserts patient and restores heap property via heapifyUp. O(log n). */
    public void insert(EmergencyPatient p) {
        if (size >= capacity) {
            System.out.println("Heap is full. Cannot add more patients.");
            return;
        }
        heap[size] = p;
        size++;
        heapifyUp(size - 1);
    }

    private void heapifyUp(int i) {
        while (i > 0 && heap[parent(i)].getSeverity() < heap[i].getSeverity()) {
            swap(i, parent(i));
            i = parent(i);
        }
    }

    /** Extracts and returns the highest priority patient. O(log n). */
    public EmergencyPatient extractMax() {
        if (size <= 0) return null;
        EmergencyPatient max = heap[0];
        heap[0] = heap[size - 1];
        size--;
        heapifyDown(0);
        return max;
    }

    private void heapifyDown(int i) {
        int largest = i;
        int l = leftChild(i);
        int r = rightChild(i);
        if (l < size && heap[l].getSeverity() > heap[largest].getSeverity())
            largest = l;
        if (r < size && heap[r].getSeverity() > heap[largest].getSeverity())
            largest = r;
        if (largest != i) {
            swap(i, largest);
            heapifyDown(largest);
        }
    }

    /** Displays all patients currently in heap. O(n). */
    public String display() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < size; i++) {
            sb.append(heap[i].toString()).append("\n");
        }
        if (sb.length() == 0) sb.append("Queue is empty.");
        return sb.toString();
    }

    public boolean isEmpty() { return size == 0; }
    public int getSize() { return size; }
}
