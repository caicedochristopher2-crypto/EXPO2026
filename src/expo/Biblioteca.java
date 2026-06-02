/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package expo;

import java.util.ArrayList;

/**
 *
 * @author TONY_VERA
 */
public class Biblioteca {
    private Usuario[] listaUsuarios = new Usuario[100];
    private MaterialBiblioteca[] listaMateriales = new MaterialBiblioteca[100];
    private Prestamo[] listaPrestamos = new Prestamo[100];

    private int contUsuarios = 0;
    private int contMateriales = 0;
    private int contPrestamos = 0;

    public Usuario[] getListaUsuarios() {
        return listaUsuarios;
    }

    public void setListaUsuarios(Usuario[] listaUsuarios) {
        this.listaUsuarios = listaUsuarios;
    }

    public MaterialBiblioteca[] getListaMateriales() {
        return listaMateriales;
    }

    public void setListaMateriales(MaterialBiblioteca[] listaMateriales) {
        this.listaMateriales = listaMateriales;
    }

    public Prestamo[] getListaPrestamos() {
        return listaPrestamos;
    }

    public void setListaPrestamos(Prestamo[] listaPrestamos) {
        this.listaPrestamos = listaPrestamos;
    }

    public int getContUsuarios() {
        return contUsuarios;
    }

    public void setContUsuarios(int contUsuarios) {
        this.contUsuarios = contUsuarios;
    }

    public int getContMateriales() {
        return contMateriales;
    }

    public void setContMateriales(int contMateriales) {
        this.contMateriales = contMateriales;
    }

    public int getContPrestamos() {
        return contPrestamos;
    }

    public void setContPrestamos(int contPrestamos) {
        this.contPrestamos = contPrestamos;
    }
    
    

    public void agregarUsuario(Usuario u) {
        if (contUsuarios < listaUsuarios.length) {
            listaUsuarios[contUsuarios] = u;
            contUsuarios++;
        }
    }

    public void agregarMaterial(MaterialBiblioteca m) {
        if (contMateriales < listaMateriales.length) {
            listaMateriales[contMateriales] = m;
            contMateriales++;
        }
    }

    public void realizarPrestamo(int idUsuario, int codMaterial, String fecha) throws Exception {
        if (contPrestamos >= 3) {
            throw new Exception("Límite de préstamos activos en el sistema alcanzado.");
        }

        Usuario u = buscarUsuario(idUsuario);
        MaterialBiblioteca m = buscarMaterial(codMaterial);

        if (u == null) throw new Exception("Usuario no encontrado.");
        if (m == null) throw new Exception("Material no encontrado.");

        
        if (m instanceof IPrestamo) {
            ((IPrestamo) m).prestar(); 
            Prestamo p = new Prestamo(u, m, fecha);
            listaPrestamos[contPrestamos] = p;
            contPrestamos++;
            System.out.println("Préstamo registrado exitosamente.");
        } else {
            throw new Exception("El material '" + m.getTitulo() + "' es de solo consulta (ej. Tesis) y no puede ser prestado.");
        }
    }

    public void devolverMaterial(int codMaterial, int diasRetraso) throws Exception {
        boolean encontrado = false;
        for (int i = 0; i < contPrestamos; i++) {
            Prestamo p = listaPrestamos[i];
            if (p != null && p.getMaterial().getCodigo() == codMaterial) {
                encontrado = true;
                
                if (p.getMaterial() instanceof IPrestamo) {
                    ((IPrestamo) p.getMaterial()).devolver();
                }

               
                double multa = p.getMaterial().calcularMulta(diasRetraso);
                p.setMulta(multa);
                System.out.println("Devolución exitosa. Multa a pagar: $" + multa);
                
                
                listaPrestamos[i] = null; 
                break;
            }
        }
        if (!encontrado) {
            throw new Exception("Error: Intento de devolver un prestamo inexistente para el codigo " + codMaterial);
        }
    }

    private Usuario buscarUsuario(int id) {
        for (int i = 0; i < contUsuarios; i++) {
            if (listaUsuarios[i].getId() == id) return listaUsuarios[i];
        }
        return null;
    }

    private MaterialBiblioteca buscarMaterial(int codigo) {
        for (int i = 0; i < contMateriales; i++) {
            if (listaMateriales[i].getCodigo() == codigo) return listaMateriales[i];
        }
        return null;
    }

    public void mostrarMateriales() {
        for (int i = 0; i < contMateriales; i++) {
            listaMateriales[i].mostrarInformacion();
        }
    }
}   