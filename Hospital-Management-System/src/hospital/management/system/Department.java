/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospital.management.system;

public class Department {
    private int id;
    private String name;
    private String head;
    private int floor;

    public Department(int id, String name, String head, int floor) {
        this.id = id;
        this.name = name;
        this.head = head;
        this.floor = floor;
    }
}