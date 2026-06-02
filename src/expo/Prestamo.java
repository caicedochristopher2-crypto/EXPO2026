/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package expo;

/**
 *
 * @author TONY_VERA
 */
public class Prestamo {
    private Usuario usuario; 
    private MaterialBiblioteca material; 
    private String fechaPrestamo;
    private String fechaDevolucion;
    private double multa;

    public Prestamo(Usuario usuario, MaterialBiblioteca material, String fechaPrestamo) {
        this.usuario = usuario;
        this.material = material;
        this.fechaPrestamo = fechaPrestamo;
        this.multa = 0.0;
        
    
    }

    public String getFechaPrestamo() {
        return fechaPrestamo;
    }

    public void setFechaPrestamo(String fechaPrestamo) {
        this.fechaPrestamo = fechaPrestamo;
    }

    public Usuario getUsuario() { return usuario; }
    public MaterialBiblioteca getMaterial() { return material; }
    
    public void setFechaDevolucion(String fechaDevolucion) { this.fechaDevolucion = fechaDevolucion; }
    public void setMulta(double multa) { this.multa = multa; }

    public void mostrarDetalle() {
        System.out.println("Usuario: " + usuario.getNombres() + " | Material: " + material.getTitulo() + " | Multa: $" + multa);
    }
}