package datastructures;

import model.Patient;

public class BSTNode {
    public Patient patient;
    public BSTNode left;
    public BSTNode right;

    public BSTNode(Patient patient) {
        this.patient = patient;
        this.left = null;
        this.right = null;
    }
}
