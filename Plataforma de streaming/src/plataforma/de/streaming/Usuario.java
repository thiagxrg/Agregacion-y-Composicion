/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package plataforma.de.streaming;

/**
 *
 * @author thiag
 */
public class Usuario {
    private String name;
    private String correo;

    public Usuario(String name, String correo) {
        this.name = name;
        this.correo = correo;
    }
    

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }
    
    
  
    
}
