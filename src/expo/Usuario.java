/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package expo;

/**
 *
 * @author TONY_VERA
 */
public abstract class Usuario {
    private int id;
    private int cedula;
    private String nombres;
    private int edad;
    private String direccionDomicilio;

    public Usuario(int id, int cedula, String nombres, int edad, String direccionDomicilio) throws Exception {
        this.id = id;
        this.cedula = cedula;
        this.nombres = nombres;
        setEdad(edad); 
        this.direccionDomicilio = direccionDomicilio;
    
    }

    public int getCedula() {
        return cedula;
    }

    public void setCedula(int cedula) {
        this.cedula = cedula;
    }

    public String getDireccionDomicilio() {
        return direccionDomicilio;
    }

    public void setDireccionDomicilio(String direccionDomicilio) {
        this.direccionDomicilio = direccionDomicilio;
    }

    public int getId() { return id; }
    public String getNombres() { return nombres; }

    public void setEdad(int edad) throws Exception {
        if (edad < 0) {
            throw new Exception("Error: La edad no puede ser negativa.");
        }
        this.edad = edad;
    }

    public void consultarMateriales() {
        System.out.println("Consultando materiales...");
    }

    public void solicitarPrestamo() {
        System.out.println("Solicitando prestamo...");
    }

    public void datosUsuario() {
        System.out.println("Id: " + id + " | Cedula: " + cedula + " | Nombre: " + nombres + " | Edad: " + edad);
    }
}