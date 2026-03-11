/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema.de.publicación.editorial;

/**
 *
 * @author thiag
 */
public class Capitulo {
    private String titulo;
    private String numeroPag;

    public Capitulo(String titulo, String numeroPag) {
        this.titulo = titulo;
        this.numeroPag = numeroPag;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getNumeroPag() {
        return numeroPag;
    }

    public void setNumeroPag(String numeroPag) {
        this.numeroPag = numeroPag;
    }
    
    
}
