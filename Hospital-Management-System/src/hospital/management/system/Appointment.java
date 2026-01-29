/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospital.management.system;

/**
 *
 * @author HP
 */
public class Appointment {
    private int id;
    private int patientID;
    private int doctorID;
    private String date;
    private String time;
    private boolean isCompleted;

    public Appointment(int id, int patientID, int doctorID, String date, String time) {
        this.id = id;
        this.patientID = patientID;
        this.doctorID = doctorID;
        this.date = date;
        this.time = time;
        this.isCompleted = false;
    }

    public int getPatientID() {
        return patientID;
    }

    public String getDate() {
        return date;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public void markCompleted() {
        this.isCompleted = true;
    }
}
