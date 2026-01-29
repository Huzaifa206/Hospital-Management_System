/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospital.management.system;

/**
 *
 * @author HP
 */
public class Doctor extends Person {
    private String specialization;
    private String department;
    private String availability;
    private String role;
    private String shiftTiming;
    
    public Doctor(String specialization, String department, String availability, String role, String shiftTiming, int id, String name, String contact) {
        super(id, name, contact);
        this.specialization = specialization;
        this.department = department;
        this.availability = availability;
        this.role = role;
        this.shiftTiming = shiftTiming;
    }
   
    @Override
    public String getDetails() {
        return name + " (Dr.) - " + specialization;
    }

    public Billing confirmBilling(Appointment appointment, double amount) {
        return new Billing(0, appointment.getPatientID(), amount, "Confirmed", appointment.getDate());
    }
}