/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema_de_gestion_de_la_biblioteca;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Amparo
 */
public class Estudiante extends Usuario_biblioteca {

    private String nombre_carrera;
    private List<Libro> librosPrestados;

    public Estudiante(String nombre, String id, String correo_electronico, String nombre_carrera, String librosPrestados) {
        super(nombre, id, correo_electronico);
        this.nombre_carrera = nombre_carrera;
        this.librosPrestados = new ArrayList<>();

    }
     public String getnombre_carrera() {
        return nombre_carrera;
    }

    public List<Libro> getlibrosPrestados() {
        return librosPrestados;
    }

    

    public String listado_nombre_carrera() {
        return nombre_carrera + " , " + getnombre();
    }

    @Override
    public void realizarPrestamo(Libro libro) {
        // Límite: 3 libros, 15 días
        if (librosPrestados.size() < 3) {
            super.realizarPrestamo(libro);
        } else {
            System.out.println("Límite de préstamos alcanzado");
        }
    }

}
