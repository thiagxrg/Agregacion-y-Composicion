/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package automotive.workshop;

import java.time.LocalDate;
import java.util.ArrayList;

/**
 *
 * @author thiag
 */
public class OrderService {
    private LocalDate date;
    private String description;
    private ArrayList<Job> job;
    

    public OrderService(LocalDate date, String description) {
        this.date = date;
        this.description = description;
    }
    
    public void addJob(String description, float cost){
        Job job = new Job(description, cost);
        this.job.add(job);
        
    }
    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
    
    
}
