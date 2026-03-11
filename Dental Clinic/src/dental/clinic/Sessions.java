/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dental.clinic;

import java.time.LocalDate;

/**
 *
 * @author thiag
 */
public class Sessions {
    private LocalDate date;
    private String procedureperformed;
    
    public Sessions(LocalDate date, String procedureperformed) {
        this.date = date;
        this.procedureperformed = procedureperformed;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getProcedureperformed() {
        return procedureperformed;
    }

    public void setProcedureperformed(String procedureperformed) {
        this.procedureperformed = procedureperformed;
    }
    
    
    
}
