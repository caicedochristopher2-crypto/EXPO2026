/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package expo;

/**
 *
 * @author TONY_VERA
 */
public class Libro extends MaterialBiblioteca implements IPrestamo {
    private String genero;
    private int numeroPaginas;

    public Libro(String genero, int numeroPaginas, int codigo, String titulo, String autor, int anioPublicacion) throws Exception {
        super(codigo, titulo, autor, anioPublicacion);
        this.genero = genero;
        this.numeroPaginas = numeroPaginas;
        
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getNumeroPaginas() {
        return numeroPaginas;
    }

    public void setNumeroPaginas(int numeroPaginas) {
        this.numeroPaginas = numeroPaginas;
    }

    @Override
    public double calcularMulta(int diasRetraso) {
        return 0.50 * diasRetraso;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Libro - Codigo: " + getCodigo() + " | Titulo: " + getTitulo() + " | Disponible: " + isDisponible());
    }

    @Override
    public void prestar() throws Exception {
        if (!isDisponible()) {
            throw new Exception("El libro '" + getTitulo() + "' no esta disponible en este momento.");
        }
        setDisponible(false); 
    }

    @Override
    public void devolver() {
        setDisponible(true); 
    }
}

   
    
    

    

    
