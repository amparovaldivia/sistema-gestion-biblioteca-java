public class Libro {

    protected String nombre;
    protected String titulo;
    protected String editorial;

    public Libro(String nombre, String titulo, String editorial) {
        this.nombre = nombre;
        this.titulo = titulo;
        this.editorial = editorial;

    }

    public String getNombre() {
        return nombre;
    }

    public String gettitulo() {
        return titulo;
    }

    public String geteditorial() {
        return editorial;
    }
}