/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sistema_de_gestion_de_la_biblioteca;

import java.util.ArrayList; //importar librerialistaarray
import java.util.List;


/**
 *
 *
 * @author Amparo
 */
public class sistema_de_gestion_de_biblioteca { // clase publica nombre igual al archivo

    public static void main(String[] args) { // estructura que no devuelve nada
        // solo inicializa el programa el parametro es un arreglo de string con nombre
        // args
        List<Usuario_biblioteca> listausuariobiblioteca = new ArrayList(); // las variables deben indicar su tipo,
        // variable listausuario tipo List<tipo de dato sustantivo> new nuevo objeto
        // arraylist.
        List<Libro> listalibrosbiblioteca = new ArrayList();

        Usuario_biblioteca estudiante = new Estudiante("Anacleto", "anacleto123", "anacleto.iacc.cl", "tecnico en analisis y programacion", "el_hobbit");
        Usuario_biblioteca profesor = new Profesor("Carlos", "prof", "carlos@iacc.cl", "Programacion", "Framework_para_Java");
        Usuario_biblioteca admin = new Administrador("Admin", "admin777", "admin@iacc.cl", "administracion personal", "finanzas");

        listausuariobiblioteca.add(estudiante);
        listausuariobiblioteca.add(profesor);
        listausuariobiblioteca.add(admin);

        Libro el_hobbit = new Libro("el hobbit", "el reinicio de sauron", "pompones");
        Libro Framework_para_Java = new Libro("Framework para Java", "Programacion", "cotillon");
        Libro finanzas = new Libro("finanzas", "administracion personal", "finanzas editorial");

        listalibrosbiblioteca.add(el_hobbit);
        listalibrosbiblioteca.add(finanzas);
        listalibrosbiblioteca.add(Framework_para_Java);

       // estudiante.realizarPrestamo(el_hobbit); // Aplica límites de estudiante
       // profesor.realizarPrestamo(Framework_para_Java); // Aplica límites de profesor
       // admin.realizarPrestamo(finanzas);
        //listausuariobiblioteca.add(estudiante);

        //listausuariobiblioteca.add(profesor);

        //listausuariobiblioteca.add(admin);

        Biblioteca biblioteca = new Biblioteca(listausuariobiblioteca, listalibrosbiblioteca);

        biblioteca.prestar("el hobbit", "anacleto123");
        biblioteca.generarReporteInventario();
    }
     
}
