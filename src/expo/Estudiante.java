/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package expo;

/**
 *
 * @author TONY_VERA
 */
public class Estudiante extends Usuario {
    private String carrera;
    private String semestre;

    public Estudiante(String carrera, String semestre, int id, int cedula, String nombres, int edad, String direccionDomicilio) throws Exception {
        super(id, cedula, nombres, edad, direccionDomicilio);
        this.carrera = carrera;
        this.semestre = semestre;
        
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    public String getSemestre() {
        return semestre;
    }

    public void setSemestre(String semestre) {
        this.semestre = semestre;
    }

    public void datosEstudiante() {
        System.out.println("Carrera: " + carrera + " | Semestre: " + semestre);
    }
}

