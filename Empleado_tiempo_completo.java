public class Empleado_tiempo_completo extends Empleado{
    // Esta clase hereda de Empleado y tiene sus propios atributos.
    private double salarioAnual; //salarioAnual solo puede ser accedido 
    //y modificado dentro de la misma clase 
    private double bonoSalud; // Atributo único

    // El constructor llama al constructor del padre con super(que tiene el String nombre, String numeroIdentificacion).
    public Empleado_tiempo_completo(String nombre, String numeroIdentificacion, double salarioAnual) {
        super(nombre, numeroIdentificacion);
        this.salarioAnual = salarioAnual;
        this.bonoSalud = 1500;
    }

    // Proporciona una implementación específica para calcular_pago().
    @Override
    public double calcularPago() {
        return (this.salarioAnual / 12) + (this.bonoSalud / 12);
    }
}

