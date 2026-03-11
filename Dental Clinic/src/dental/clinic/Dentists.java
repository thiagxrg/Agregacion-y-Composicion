/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package dental.clinic;

import java.util.ArrayList;

/**
 *
 * @author thiag
 */
public class Dentists {
    private String name;
    private String specialty;
    private int numcardprofe;
    private ArrayList<Patients> patients;
    
    public Dentists(String name, String specialty, int numcardprofe) {
        this.name = name;
        this.specialty = specialty;
        this.numcardprofe = numcardprofe;
    }
    
    public void addPatients(Patients patients){
        this.patients.add(patients);
    };
    
    
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    public int getNumcardprofe() {
        return numcardprofe;
    }

    public void setNumcardprofe(int numcardprofe) {
        this.numcardprofe = numcardprofe;
    }
    
    
    
    
    
}
