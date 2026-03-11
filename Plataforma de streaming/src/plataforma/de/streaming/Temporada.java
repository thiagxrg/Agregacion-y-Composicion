/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package plataforma.de.streaming;

import java.util.ArrayList;

/**
 *
 * @author thiag
 */
public class Temporada {
    private int numeroTemporada;
    private ArrayList<Capitulo> capitulo;
    

    public Temporada(int numeroTemporada) {
        this.numeroTemporada = numeroTemporada;
    }
    
    public void aggCapitulo(String titulo, String duracion){
        Capitulo capitulo = new Capitulo(titulo, duracion);
        this.capitulo.add(capitulo);
    }

    
    public int getNumeroTemporada() {
        return numeroTemporada;
    }

    public void setNumeroTemporada(int numeroTemporada) {
        this.numeroTemporada = numeroTemporada;
    }
    
}
