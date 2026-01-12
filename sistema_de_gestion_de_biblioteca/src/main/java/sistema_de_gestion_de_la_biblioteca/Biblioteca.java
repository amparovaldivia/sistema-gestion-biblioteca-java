/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema_de_gestion_de_la_biblioteca;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.sf.jasperreports.engine.JRDataSource;
import net.sf.jasperreports.engine.JasperFillManager;
// ¡IMPORTACIONES DE JASPERREPORTS!
import net.sf.jasperreports.engine.JRDataSource;
import net.sf.jasperreports.engine.JREmptyDataSource;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.JasperReport; //

/**
 *
 * @author Amparo
 */
public class Biblioteca {

    private List<Usuario_biblioteca> listausuariobiblioteca; // las variables deben indicar su tipo,
    // variable listausuario tipo List<tipo de dato sustantivo> new nuevo objeto
    // arraylist.
    private List<Libro> listalibrosbiblioteca;

    public Biblioteca(List<Usuario_biblioteca> listausuariobiblioteca, List<Libro> listalibrosbiblioteca) {
        this.listausuariobiblioteca = listausuariobiblioteca;
        this.listalibrosbiblioteca = listalibrosbiblioteca;
    }

    public List<Usuario_biblioteca> getListausuariobiblioteca() {
        return listausuariobiblioteca;
    }

    public void setListausuariobiblioteca(List<Usuario_biblioteca> listausuariobiblioteca) {
        this.listausuariobiblioteca = listausuariobiblioteca;
    }

    public List<Libro> getListalibrosbiblioteca() {
        return listalibrosbiblioteca;
    }

    public void setListalibrosbiblioteca(List<Libro> listalibrosbiblioteca) {
        this.listalibrosbiblioteca = listalibrosbiblioteca;
    }

    public String prestar(String nombrelibro, String usuarioid) { //metodopara prestar libro
        Usuario_biblioteca clienteencontrado = null;
        Libro libroencontrado = null;
        //for (int i=0; i<listausuariobiblioteca.size();i++){  //recorre listausuario biblioteca para encontrar usuarioid
        // es el bucle for tradicional (a veces llamado bucle con índice).
        //Su función es repetir un bloque de código un número exacto de veces controlando un contador (el índice i
        /* Usuario_biblioteca cliente = listausuariobiblioteca.get(i); //variable donde se guarda cada usuario para comparar con el id.*/

        for (Usuario_biblioteca cliente : listausuariobiblioteca) {
            if (cliente.getid().equals(usuarioid)) {
                clienteencontrado = cliente;
                break; // para la búsqueda.
            }
        }
        if (clienteencontrado == null) {
            return "Error: Usuario con ID " + usuarioid + " no encontrado.";
        }
        for (Libro libro : listalibrosbiblioteca) {
            if (libro.getNombre().equals(nombrelibro)) {
                libroencontrado = libro;
                break;
            }

        }
        if (libroencontrado == null) {
            return "libro " + nombrelibro + " no encontrado";
        }
        libroencontrado.cambiarestadoprestado(clienteencontrado, LocalDate.now());
        return null;

    }

    public void generarReporteInventario() {
        try {
            String rutaReporte = "archivo_gestion_biblioteca.jrxml";
            Map<String, Object> parametros = new HashMap<>();
            parametros.put("LIBROS_NOMBRES", new JRBeanCollectionDataSource(listalibrosbiblioteca));
            // ver que este constructor reciba tu lista de objetos Libro
            JRDataSource dataSource = new JREmptyDataSource();

            // Compila el jrxml, ingresa los datos, y crea el PDF
            JasperExportManager.exportReportToPdfFile(
                    JasperFillManager.fillReport(
                            JasperCompileManager.compileReport(rutaReporte),
                            parametros,
                            dataSource
                    ),
                    "Inventario_Biblioteca.pdf"
            );

            System.out.println("✅ Reporte generado con éxito: Inventario_Biblioteca.pdf");

        } catch (JRException e) {
            System.err.println("❌ ERROR al generar el reporte: " + e.getMessage());
            e.printStackTrace();
        }
    }

}
