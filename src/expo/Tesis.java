/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package expo;

/**
 *
 * @author TONY_VERA
 */
public class Tesis extends MaterialBiblioteca {
    private String tema;
    private String departamento;

    public Tesis(String tema, String departamento, int codigo, String titulo, String autor, int anioPublicacion) throws Exception {
        super(codigo, titulo, autor, anioPublicacion);
        this.tema = tema;
        this.departamento = departamento;
        
    }

    public String getTema() {
        return tema;
    }

    public void setTema(String tema) {
        this.tema = tema;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    @Override
    public double calcularMulta(int diasRetraso) {
        return 1.50 * diasRetraso;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Tesis - Codigo: " + getCodigo() + " | Titulo: " + getTitulo() + " | Disponible: SOLO CONSULTA");
    }
    
}