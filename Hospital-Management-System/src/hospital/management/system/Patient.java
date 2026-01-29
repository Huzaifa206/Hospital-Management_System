/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospital.management.system;


public class Patient extends Person {
    private String illness;
    private String admissionDate;

    public Patient(int id, String name, String contact, String illness, String admissionDate) {
        super(id, name, contact);
        this.illness = illness;
        this.admissionDate = admissionDate;
    }

    @Override
    public String getDetails() {
        return name + " (Patient)";
    }
}
