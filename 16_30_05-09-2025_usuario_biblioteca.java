public class Usuario_biblioteca {
	private String nombre;
	private String id;
	private String correo_electronico;
	protected String estado;

public Usuario_biblioteca(String nombre, String id, String correo_electronico) {

    


    this.nombre = nombre;
	this.id = id;
	this.correo_electronico = correo_electronico;
    this.estado = activo;
}

public String getNombre() {
	return nombre;
}
public String getid() {
    return numeroIdentificacion;
}
public String getcorreo_electronico(){
    return correo_electronico;
}
public void setCorreoElectronico(String correo) {
	this.correo_electronico = correo;
}

public String getestado(){
    return estado;
}
    public void setCorreoElectronico(String correo) {
        this.correo_electronico = correo;
}


      // Métodos comunes a TODOS los usuarios
    public void login() { /* código común */ }
    public void buscarLibro() { /* código común */ }
    

    public void realizarPrestamo(Libro libro) {
        
    }
}

	public class Estudiante extends Usuario {

		public class Profesor extends Usuario {
			@Override
			public void realizarPrestamo(Libro libro) {
				// Límite: 10 libros, 30 días
				if (librosPrestados.size() < 10) {
					super.realizarPrestamo(libro);
				} else {
					System.out.println("Límite de préstamos alcanzado");
				}
			}
		}

		public class Administrador extends Usuario {
	@Override
    public void realizarPrestamo(Libro libro) {
        // Sin límites, acceso total
        super.realizarPrestamo(libro);
    }