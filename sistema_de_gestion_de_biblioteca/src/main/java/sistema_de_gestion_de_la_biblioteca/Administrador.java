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
public class Administrador extends Usuario_biblioteca {

    private String nombre_departamento;
    private List<Libro> librosPrestados;

    public Administrador(String nombre, String id, String correo_electronico, String nombre_departamento, String librosPrestados) {
        super(nombre, id, correo_electronico);
        this.nombre_departamento = nombre_departamento;
        this.librosPrestados = new ArrayList<>();

    }

    public String getnombre_departamento() {
        return nombre_departamento;
    }

    public List<Libro> getlibrosPrestados() {
        return librosPrestados;
    }

    @Override
    public void realizarPrestamo(Libro libro) {
        // Sin límites, acceso total
        super.realizarPrestamo(libro);
    }
}
