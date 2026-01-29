/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospital.management.system;

/**
 *
 * @author HP
 */
public class Prescription {
    private int id;
    private int patientID;
    private int doctorID;
    private String medicineList;
    private String dosage;

    public Prescription(int id, int patientID, int doctorID, String medicineList, String dosage) {
        this.id = id;
        this.patientID = patientID;
        this.doctorID = doctorID;
        this.medicineList = medicineList;
        this.dosage = dosage;
    }
}