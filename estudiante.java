public class Estudiante extends Usuariobiblioteca {
    private string nombre_carrera;
    private List<Libro> librosPrestados;

    public Estudiante(string nombre, string id, string correo_electronico, string nombre_carrera, string librosPrestados){
	super(nombre, id, correo_electronico);
    this.nombre_carrera = nombre_carrera;
    this.librosPrestados =  new ArrayList<>();

}
    public string listado_nombre_carrea(){
        return nombre_carrera + " , " + getNombre();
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