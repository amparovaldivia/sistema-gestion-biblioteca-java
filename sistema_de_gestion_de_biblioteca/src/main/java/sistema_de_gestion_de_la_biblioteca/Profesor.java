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
public class Profesor extends Usuario_biblioteca {

    private String nombre_ramo;
    private List<Libro> librosPrestados;

    public Profesor(String nombre, String id, String correo_electronico, String nombre_ramo, String librosPrestados) {
        super(nombre, id, correo_electronico);
        this.nombre_ramo = nombre_ramo;
        this.librosPrestados = new ArrayList<>();
    }
    public String getnombre_ramo() {
        return nombre_ramo;
    }

    public List<Libro> getlibrosPrestados() {
        return librosPrestados;
    }

        @Override
        public void realizarPrestamo
        (Libro libro
        
            ) {
        // Límite: 10 libros, 30 días
        if (librosPrestados.size() < 10) {
                super.realizarPrestamo(libro);
            } else {
                System.out.println("Límite de préstamos alcanzado");
            }
        }
    }
