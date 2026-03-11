/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package events.company;

import java.time.LocalDate;
import java.util.ArrayList;

/**
 *
 * @author thiag
 */
public class Event {
    private String name;
    private LocalDate date;
    private String place;
    private Customer customer;
    private ArrayList<Suppliers> suppliers;
    private ArrayList<Activity> activity;

    public Event(String name, LocalDate date, String place) {
        this.name = name;
        this.date = date;
        this.place = place;
    }
    public void addCustomer(Customer customer){
        this.customer = customer;
    }
    
    public void addSupplier(Suppliers suppliers){
        this.suppliers.add(suppliers);
    }
    
    public void addActivity(String startTime,String duration,String responsible){
        Activity activity = new Activity(startTime, duration, responsible);
        this.activity.add(activity);
    }
    
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getPlace() {
        return place;
    }

    public void setPlace(String place) {
        this.place = place;
    }
    
    
}
