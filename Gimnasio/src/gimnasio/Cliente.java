/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gimnasio;

import java.util.ArrayList;

/**
 *
 * @author thiag
 */
public class Cliente {
    private String nombre;
    private String horario;
    private String correo;
    private ArrayList<Plan> plan; 

    public Cliente(String nombre, String horario, String correo) {
        this.nombre = nombre;
        this.horario = horario;
        this.correo = correo;
    }
    
    public void aggPlan(Plan plan){
        this.plan.add(plan);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }
    
    
    
}
