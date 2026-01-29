/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospital.management.system;

import java.util.ArrayList;

public class MedicalRecord {
    private int id;
    private int patientID;
    private String history;
    private String diagnosis;
    private String testResults;
    private ArrayList<Prescription> prescriptions;

    public MedicalRecord(int id, int patientID, String history, String diagnosis, String testResults) {
        this.id = id;
        this.patientID = patientID;
        this.history = history;
        this.diagnosis = diagnosis;
        this.testResults = testResults;
        this.prescriptions = new ArrayList<>();
    }

    public void addPrescription(Prescription prescription) {
        prescriptions.add(prescription);
    }

    public ArrayList<Prescription> getPrescriptions(boolean isBillingConfirmed) {
        return isBillingConfirmed ? prescriptions : new ArrayList<>();
    }
}

