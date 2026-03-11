/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package automotive.workshop;

import java.util.ArrayList;

/**
 *
 * @author thiag
 */
public class Owner {
    private String name;
    private int identification;
    private ArrayList<Vehicle> vehicle;

    public Owner(String name, int identification) {
        this.name = name;
        this.identification = identification;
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

    public int getIdentification() {
        return identification;
    }

    public void setIdentification(int identification) {
        this.identification = identification;
    }
    
    
    
}
