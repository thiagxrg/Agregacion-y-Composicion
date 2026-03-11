/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package automotive.workshop;

import java.util.ArrayList;

/**
 *
 * @author thiag
 */
public class WorkShop {
    private String name;
    private String email;
    private ArrayList<Mechanic> mechanic;
    private ArrayList<Vehicle> vehicle;

    public WorkShop(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public void addMechanic(Mechanic mechanic){
        this.mechanic.add(mechanic);
    }
    public void addVehicle(Vehicle vehicle){
        this.vehicle.add(vehicle);
    }
    
    
    
    
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    
    
}
