/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package expo;

/**
 *
 * @author TONY_VERA
 */
public class Revista extends MaterialBiblioteca implements IPrestamo {
    private int numeroEdicion;
    private String categoria;

    public Revista(int numeroEdicion, String categoria, int codigo, String titulo, String autor, int anioPublicacion) throws Exception {
        super(codigo, titulo, autor, anioPublicacion);
        this.numeroEdicion = numeroEdicion;
        this.categoria = categoria;
        
    }

    public int getNumeroEdicion() {
        return numeroEdicion;
    }

    public void setNumeroEdicion(int numeroEdicion) {
        this.numeroEdicion = numeroEdicion;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    @Override
    public double calcularMulta(int diasRetraso) {
        return 1.00 * diasRetraso;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Revista - Codigo: " + getCodigo() + " | Titulo: " + getTitulo() + " | Disponible: " + isDisponible());
    }

    @Override
    public void prestar() throws Exception {
        if (!isDisponible()) {
            throw new Exception("La revista '" + getTitulo() + "' no esta disponible.");
        }
        setDisponible(false);
    }

    @Override
    public void devolver() {
        setDisponible(true);
    }
}