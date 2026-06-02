/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package expo;
import java.util.Scanner;
/**
 *
 * @author TONY_VERA
 */
public class EXPO {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();
        int op = 0;

        do {
            System.out.println("\n--- SISTEMA DE GESTION DE BIBLIOTECA ---");
            System.out.println("1. Registrar Usuario");
            System.out.println("2. Registrar Material");
            System.out.println("3. Realizar Prestamo");
            System.out.println("4. Devolver Material");
            System.out.println("5. Mostrar Materiales Disponibles");
            System.out.println("6. Salir");
            System.out.print("Ingrese una opcion: ");
            
            try {
                op = sc.nextInt();
                sc.nextLine(); 

                switch (op) {
                    case 1:
                        registrarUsuario(sc, biblioteca);
                        break;
                    case 2:
                        registrarMaterial(sc, biblioteca);
                        break;
                    case 3:
                        System.out.println("\n--- REALIZAR PRESTAMO ---");
                        System.out.print("Ingrese ID del Usuario: ");
                        int idUsuario = sc.nextInt();
                        System.out.print("Ingrese Codigo del Material: ");
                        int codMaterial = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Ingrese Fecha del Prestamo (DD/MM/AAAA): ");
                        String fecha = sc.nextLine();
                        
                      
                        biblioteca.realizarPrestamo(idUsuario, codMaterial, fecha);
                        break;
                    case 4:
                        System.out.println("\n--- DEVOLVER MATERIAL ---");
                        System.out.print("Ingrese Codigo del Material a devolver: ");
                        int codDevolucion = sc.nextInt();
                        System.out.print("Ingrese dias de retraso (0 si no hay): ");
                        int diasRetraso = sc.nextInt();
                        sc.nextLine();
                        
                        
                        biblioteca.devolverMaterial(codDevolucion, diasRetraso);
                        break;
                    case 5:
                        System.out.println("\n--- CATALOGO DE MATERIALES ---");
                        biblioteca.mostrarMateriales();
                        break;
                    case 6:
                        System.out.println("Saliendo del sistema...");
                        break;
                    default:
                        System.out.println("Opcion no valida.");
                }
            } catch (Exception e) {
                System.out.println("ERROR: " + e.getMessage());
                sc.nextLine(); 
            }
        } while (op != 6);
        
        sc.close();
    }

    private static void registrarUsuario(Scanner sc, Biblioteca biblioteca) throws Exception {
        System.out.println("\n--- REGISTRAR USUARIO ---");
        System.out.println("1. Estudiante | 2. Docente");
        System.out.print("Tipo: ");
        int tipo = sc.nextInt();
        sc.nextLine();

        System.out.print("ID: ");
        int id = sc.nextInt();
        System.out.print("Cedula: ");
        int cedula = sc.nextInt();
        sc.nextLine();
        System.out.print("Nombres: ");
        String nombres = sc.nextLine();
        System.out.print("Edad: ");
        int edad = sc.nextInt();
        sc.nextLine();
        System.out.print("Direccion: ");
        String direccion = sc.nextLine();

        if (tipo == 1) {
            System.out.print("Carrera: ");
            String carrera = sc.nextLine();
            System.out.print("Semestre: ");
            String semestre = sc.nextLine();
            Estudiante e = new Estudiante(carrera, semestre, id, cedula, nombres, edad, direccion);
            biblioteca.agregarUsuario(e);
            System.out.println("Estudiante registrado con exito.");
        } else if (tipo == 2) {
            System.out.print("Departamento: ");
            String dep = sc.nextLine();
            System.out.print("Especialidad: ");
            String esp = sc.nextLine();
            Docente d = new Docente(dep, esp, id, cedula, nombres, edad, direccion);
            biblioteca.agregarUsuario(d);
            System.out.println("Docente registrado con exito.");
        } else {
            System.out.println("Tipo de usuario incorrecto.");
        }
    }

    private static void registrarMaterial(Scanner sc, Biblioteca biblioteca) throws Exception {
        System.out.println("\n--- REGISTRAR MATERIAL ---");
        System.out.println("1. Libro | 2. Revista | 3. Tesis");
        System.out.print("Tipo: ");
        int tipo = sc.nextInt();
        sc.nextLine();

        System.out.print("Codigo: ");
        int cod = sc.nextInt();
        sc.nextLine();
        System.out.print("Titulo: ");
        String titulo = sc.nextLine();
        System.out.print("Autor: ");
        String autor = sc.nextLine();
        System.out.print("Anio de Publicacion: ");
        int anio = sc.nextInt();
        sc.nextLine();

        switch (tipo) {
            case 1:
                System.out.print("Genero: ");
                String genero = sc.nextLine();
                System.out.print("Numero de Paginas: ");
                int pags = sc.nextInt();
                Libro l = new Libro(genero, pags, cod, titulo, autor, anio);
                biblioteca.agregarMaterial(l);
                System.out.println("Libro registrado con exito.");
                break;
            case 2:
                System.out.print("Numero de Edicion: ");
                int edicion = sc.nextInt();
                sc.nextLine();
                System.out.print("Categoria: ");
                String categoria = sc.nextLine();
                Revista r = new Revista(edicion, categoria, cod, titulo, autor, anio);
                biblioteca.agregarMaterial(r);
                System.out.println("Revista registrada con exito.");
                break;
            case 3:
                System.out.print("Tema: ");
                String tema = sc.nextLine();
                System.out.print("Departamento: ");
                String dep = sc.nextLine();
                Tesis t = new Tesis(tema, dep, cod, titulo, autor, anio);
                biblioteca.agregarMaterial(t);
                System.out.println("Tesis registrada con exito.");
                break;
            default:
                System.out.println("Tipo de material incorrecto.");
        }
    }
}