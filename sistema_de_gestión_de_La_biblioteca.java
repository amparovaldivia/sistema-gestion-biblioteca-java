import java.util.ArrayList; //importar librerialistaarray
import java.util.List;

public class sistema_de_gestión_de_La_biblioteca { // clase publica nombre igual al archivo
    public static void main(String[] args) { // estructura que no devuelve nada
        // solo inicializa el programa el parametro es un arreglo de string con nombre
        // args
        List<Usuariobiblioteca> listausuariobiblioteca = new ArrayList<>(); // las variables deben indicar su tipo,
        // variable listausuario tipo List<tipo de dato sustantivo> new nuevo objeto
        // arraylist.

        Usuariobiblioteca estudiante = new Estudiante("Anacleto", "anacleto123", "anacleto.iacc.cl");
        Usuariobiblioteca profesor = new Profesor("Carlos", "prof", "carlos@iacc.cl");
        Usuariobiblioteca admin = new Administrador("Admin", "admin777", "admin@iacc.cl");
        listausuariobiblioteca.add(estudiante);
        listausuariobiblioteca.add(profesor);
        listausuariobiblioteca.add(admin);

        estudiante.realizarPrestamo(libro1); // Aplica límites de estudiante
        profesor.realizarPrestamo(libro1); // Aplica límites de profesor
        admin.realizarPrestamo(libro1);
    }

}
