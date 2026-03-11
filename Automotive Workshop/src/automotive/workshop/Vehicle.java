package automotive.workshop;

import java.time.LocalDate;
import java.util.ArrayList;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author thiag
 */
public class Vehicle {
    private String plate;
    private String model;
    private OrderService orderService;
    
    public Vehicle(String plate, String model, Owner owner) {
        this.plate = plate;
        this.model = model;
    }
    
    public void addOrderService(LocalDate date, String description){
        this.orderService = new OrderService(date, description); 
    }
    
    public String getPlate() {
        return plate;
    }

    public void setPlate(String plate) {
        this.plate = plate;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }


    
}
