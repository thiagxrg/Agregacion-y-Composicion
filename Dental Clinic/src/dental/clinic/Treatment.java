/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dental.clinic;

import java.time.LocalDate;
import java.util.ArrayList;

/**
 *
 * @author thiag
 */
public class Treatment {
    private LocalDate startDate;
    private String diagnosis;
    private float estimatedCost;
    private ArrayList<Sessions> sessions;
    
    public Treatment(LocalDate startDate, String diagnosis, float estimatedCost) {
        this.startDate = startDate;
        this.diagnosis = diagnosis;
        this.estimatedCost = estimatedCost;
    }
    
    public void añadirSessions(LocalDate date, String procedureperformed){
        Sessions sessions = new Sessions(date, procedureperformed);
        this.sessions.add(sessions);
        
    };

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }

    public float getEstimatedCost() {
        return estimatedCost;
    }

    public void setEstimatedCost(float estimatedCost) {
        this.estimatedCost = estimatedCost;
    }
    
    
    
}
