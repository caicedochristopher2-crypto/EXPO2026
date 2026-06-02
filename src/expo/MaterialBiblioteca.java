/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package expo;

/**
 *
 * @author TONY_VERA
 */
public abstract class MaterialBiblioteca {
    private int codigo;
    private String titulo;
    private String autor;
    private int anioPublicacion; 
    private boolean disponible; 

    public MaterialBiblioteca(int codigo, String titulo, String autor, int anioPublicacion) throws Exception {
        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        setAnioPublicacion(anioPublicacion); 
        this.disponible = true; 
        
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getCodigo() { return codigo; }
    public String getTitulo() { return titulo; }
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }

    public void setAnioPublicacion(int anio) throws Exception {
        if (anio < 1000 || anio > 2026) {
            throw new Exception("Error: Anio de publicacion invalido.");
        }
        this.anioPublicacion = anio;
    }

    public abstract double calcularMulta(int diasRetraso);
    public abstract void mostrarInformacion(); 
}