/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema_de_gestion_de_la_biblioteca;

import java.time.LocalDate;

/**
 *
 * @author Amparo
 */
public class Libro {

    protected String nombre;
    protected String titulo;
    protected String editorial;
    public boolean esta_prestado;
    public LocalDate fechaPrestamo;
    private Usuario_biblioteca cliente;
    

    public Libro(String nombre, String titulo, String editorial) {
        this.nombre = nombre;
        this.titulo = titulo;
        this.editorial = editorial;
        this.esta_prestado = false;
        
  

    }
     // --- Constructor por defecto para jasperreport ---
    public Libro() {
        // Inicializa a valores predeterminados si es necesario
        this.nombre = "";
        this.titulo = "";
        this.editorial = "";
        this.esta_prestado = false;
        // fechaPrestamo y cliente pueden ser null por defecto
    }

    public String getNombre() {
        return nombre;
    }

    public String getTitulo() {
        return titulo;
    }

    public String geteditorial() {
        return editorial;
    }
    public boolean getEsta_prestado(){
        return esta_prestado;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }
     public Usuario_biblioteca getcliente(){
        return cliente;
    }

    public void setFechaPrestamo(LocalDate fechaPrestamo) {
        this.fechaPrestamo = fechaPrestamo;
    }
  
    public boolean cambiarestadoprestado(Usuario_biblioteca cliente, LocalDate fechaPrestamo ){
        this.cliente=cliente;
        this.fechaPrestamo=fechaPrestamo;
        esta_prestado=true;
        return esta_prestado;
    }
}
