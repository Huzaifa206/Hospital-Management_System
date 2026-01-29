/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospital.management.system;

public class Billing {
    private int id;
    private int patientID;
    private double amount;
    private String paymentStatus;
    private String date;

    public Billing(int id, int patientID, double amount, String paymentStatus, String date) {
        this.id = id;
        this.patientID = patientID;
        this.amount = amount;
        this.paymentStatus = paymentStatus;
        this.date = date;
    }

    public boolean isConfirmed() {
        return "Confirmed".equalsIgnoreCase(paymentStatus);
    }
}