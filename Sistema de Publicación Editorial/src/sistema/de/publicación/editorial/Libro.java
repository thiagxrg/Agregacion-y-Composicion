/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema.de.publicación.editorial;

import java.time.LocalDate;
import java.util.ArrayList;

/**
 *
 * @author thiag
 */
public class Libro {
    private String titulo;
    private String ISBN;
    private LocalDate fechaPublicacion;
    private ArrayList<Capitulo> capitulo;
    
    public Libro(String titulo, String ISBN, LocalDate fechaPublicacion) {
        this.titulo = titulo;
        this.ISBN = ISBN;
        this.fechaPublicacion = fechaPublicacion;
    }
    
    public void aggCapitulo(String titulo, String numeroPag){
        Capitulo capitulo = new Capitulo(titulo, numeroPag);
        this.capitulo.add(capitulo);
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getISBN() {
        return ISBN;
    }

    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    public LocalDate getFechaPublicacion() {
        return fechaPublicacion;
    }

    public void setFechaPublicacion(LocalDate fechaPublicacion) {
        this.fechaPublicacion = fechaPublicacion;
    }
    
    
}
