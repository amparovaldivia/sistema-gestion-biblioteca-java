public class Usuariobiblioteca {
    private string nombre;
    private string id;
    private string correo_electronico;
    protected string estado;
public Usuariobiblioteca(string nombre, string id, string correo_electronico) {

    this.nombre = nombre;
	this.id = id;
	this.correo_electronico = correo_electronico;
    this.estado = activo;
}

public string getNombre() {
	return nombre;
}
public string getid() {
    return numeroIdentificacion;
}
public string getcorreo_electronico(){
    return correo_electronico;
}
public void setCorreoElectronico(String correo) {
	this.correo_electronico = correo;
}

public string getestado(){
    return estado;
}
    


      // Métodos comunes a TODOS los usuarios
    public void login() { /* código común */ }
    public void buscarLibro() { /* código común */ }
    

public boolean realizarPrestamo(Libro libro) { 
        return true;
    }
}




