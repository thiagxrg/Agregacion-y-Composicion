/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package events.company;

/**
 *
 * @author thiag
 */
public class Activity {
    private String startTime;
    private String duration;
    private String responsible;

    public Activity(String startTime, String duration, String responsible) {
        this.startTime = startTime;
        this.duration = duration;
        this.responsible = responsible;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public String getResponsible() {
        return responsible;
    }

    public void setResponsible(String responsible) {
        this.responsible = responsible;
    }
    
    
           
            
}
