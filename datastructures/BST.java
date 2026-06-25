package datastructures;

import model.Patient;

/**
 * Binary Search Tree for Patient Management.
 *
 * Operations:
 * - insert: O(log n) average, O(n) worst case
 * - search: O(log n) average, O(n) worst case
 * - delete: O(log n) average, O(n) worst case
 * - inorder: O(n)
 *
 * Property: left < root < right (based on patientId)
 */
public class BST {
    private BSTNode root;

    public BST() {
        root = null;
    }

    public BSTNode getRoot() { return root; }

    /** Inserts a patient into BST. O(log n) average. */
    public void insert(Patient patient) {
        root = insertRec(root, patient);
    }

    private BSTNode insertRec(BSTNode root, Patient patient) {
        if (root == null) {
            root = new BSTNode(patient);
            return root;
        }
        if (patient.getPatientId() < root.patient.getPatientId())
            root.left = insertRec(root.left, patient);
        else if (patient.getPatientId() > root.patient.getPatientId())
            root.right = insertRec(root.right, patient);
        return root;
    }

    /** Searches for a patient by ID. Returns null if not found. O(log n) average. */
    public Patient search(int id) {
        BSTNode res = searchRec(root, id);
        return (res == null) ? null : res.patient;
    }

    private BSTNode searchRec(BSTNode root, int id) {
        if (root == null || root.patient.getPatientId() == id)
            return root;
        if (id < root.patient.getPatientId())
            return searchRec(root.left, id);
        return searchRec(root.right, id);
    }

    /** Deletes a patient by ID. O(log n) average. */
    public void delete(int id) {
        root = deleteRec(root, id);
    }

    private BSTNode deleteRec(BSTNode root, int id) {
        if (root == null) return null;
        if (id < root.patient.getPatientId())
            root.left = deleteRec(root.left, id);
        else if (id > root.patient.getPatientId())
            root.right = deleteRec(root.right, id);
        else {
            // Node found - handle deletion cases
            if (root.left == null) return root.right;
            if (root.right == null) return root.left;
            // Two children: replace with inorder successor
            BSTNode successor = root.right;
            while (successor.left != null) successor = successor.left;
            root.patient = successor.patient;
            root.right = deleteRec(root.right, successor.patient.getPatientId());
        }
        return root;
    }

    /** Inorder traversal: returns formatted string. O(n). */
    public String inorder() {
        StringBuilder sb = new StringBuilder();
        inorderRec(root, sb);
        return sb.toString();
    }

    private void inorderRec(BSTNode node, StringBuilder sb) {
        if (node != null) {
            inorderRec(node.left, sb);
            sb.append(node.patient.toString()).append("\n");
            inorderRec(node.right, sb);
        }
    }

    /** Counts total nodes. O(n). */
    public int countNodes() {
        return countRec(root);
    }

    private int countRec(BSTNode node) {
        if (node == null) return 0;
        return 1 + countRec(node.left) + countRec(node.right);
    }

    /** Returns all patients as an array (two-pass inorder traversal). O(n). */
    public Patient[] getAllPatients() {
        int n = countNodes();
        Patient[] result = new Patient[n];
        fillInorder(root, result, new int[]{0});
        return result;
    }

    private void fillInorder(BSTNode node, Patient[] arr, int[] idx) {
        if (node != null) {
            fillInorder(node.left, arr, idx);
            arr[idx[0]++] = node.patient;
            fillInorder(node.right, arr, idx);
        }
    }
}
