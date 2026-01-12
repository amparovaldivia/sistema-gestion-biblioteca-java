public abstract class Empleado {   //porque solo contiene parte de los atributos.
    protected String nombre;  //protected para la herencia es parte del encapsulamiento
                //como public, private, default.
    protected String numeroIdentificacion;
    
    // Inicializa los atributos comunes a todas las clases hijas.
    public Empleado(String nombre, String numeroIdentificacion) {  //string porque puede contener
        // letras o ceros antes del numero.
        this.nombre = nombre;
        this.numeroIdentificacion = numeroIdentificacion;
    }

    public String getNombre() {
        return nombre;
    }

    public String getNumeroIdentificacion() {
        return numeroIdentificacion;
    }

    // Este método es abstracto, lo que significa que cada clase hija
    // debe proporcionar su propia implementación para calcular el pago.
    public abstract double calcularPago();  //metodo sin cuerpo, 
    // este debe estar en la clase hija.
} 

