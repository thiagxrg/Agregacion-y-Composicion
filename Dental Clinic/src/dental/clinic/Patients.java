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
public class Patients {
    private String name;
    private int document;
    private int phone;
    private ArrayList<Treatment> treatment;

    public Patients(String name, int document, int phone) {
        this.name = name;
        this.document = document;
        this.phone = phone;
    }
    
    public void addTreatment(LocalDate startDate, String diagnosis, float estimatedCost){
        Treatment treatmnet = new Treatment(startDate, diagnosis, estimatedCost);
        this.treatment.add(treatmnet);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getDocument() {
        return document;
    }

    public void setDocument(int document) {
        this.document = document;
    }

    public int getPhone() {
        return phone;
    }

    public void setPhone(int phone) {
        this.phone = phone;
    }
    
    
}
