/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema_de_gestion_de_la_biblioteca;

/**
 *
 * @author Amparo
 */
public class Multa {

    private int monto;
    private String motivo;
    private String fechageneracion;
    private boolean estapagada;

    public Multa(int monto, String motivo, String fechageneracion, boolean estapagada) {
        super();
        this.monto = monto;
        this.motivo = motivo;
        this.fechageneracion = fechageneracion;
        this.estapagada = estapagada;
    }

    public int getMonto() {
        return monto;
    }

    public void setMonto(int monto) {
        this.monto = monto;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getFechageneracion() {
        return fechageneracion;
    }

    public void setFechageneracion(String fechageneracion) {
        this.fechageneracion = fechageneracion;
    }

    public boolean isEstapagada() {
        return estapagada;
    }

    public void setEstapagada(boolean estapagada) {
        this.estapagada = estapagada;
    }
}
