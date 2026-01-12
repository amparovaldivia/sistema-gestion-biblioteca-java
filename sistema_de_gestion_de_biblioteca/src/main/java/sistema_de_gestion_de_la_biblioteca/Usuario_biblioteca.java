/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema_de_gestion_de_la_biblioteca;

/**
 *
 * @author Amparo
 */
public class Usuario_biblioteca {

    private String nombre;
    private String id;
    private String correo_electronico;
    protected String estado;

    public Usuario_biblioteca(String nombre, String id, String correo_electronico) {

        this.nombre = nombre;
        this.id = id;
        this.correo_electronico = correo_electronico;
        this.estado = "activo";
    }

    public String getnombre() {
        return nombre;
    }

    public String getid() {
        return id;
    }

    public String getcorreo_electronico() {
        return correo_electronico;
    }

    public void setCorreo_electronico(String correo) {
        this.correo_electronico = correo;
    }

    public String getestado() {
        return estado;
    }

    

    // Métodos comunes a TODOS los usuarios
    public void login() {
        /* código común */ }

    public void buscarLibro() {
        /* código común */ }

    public void realizarPrestamo(Libro libro) {

    }
}

