import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Guarda la coleccion de libros y ofrece las operaciones sobre ella:
 * cargar desde archivo, listar y buscar.
 */
public class Biblioteca {

    private ArrayList<Libro> libros;

    public Biblioteca() {
        libros = new ArrayList<>();
    }

    /**
     * Lee el archivo linea por linea. Cada linea tiene el formato:
     * titulo,autor,genero,año
     */
    public void cargarDesdeArchivo(String rutaArchivo) {
        try (BufferedReader lector = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            while ((linea = lector.readLine()) != null) {
                if (linea.trim().isEmpty()) {
                    continue; // salteamos lineas vacias
                }
                String[] datos = linea.split(",");
                String titulo = datos[0].trim();
                String autor = datos[1].trim();
                String genero = datos[2].trim();
                int año = Integer.parseInt(datos[3].trim());
                libros.add(new Libro(titulo, autor, genero, año));
            }
        } catch (IOException e) {
            System.out.println("No se pudo leer el archivo: " + e.getMessage());
        }
    }

    public ArrayList<Libro> getLibros() {
        return libros;
    }

    /** Devuelve los libros cuyo autor contiene el texto buscado (sin importar mayusculas). */
    public ArrayList<Libro> buscarPorAutor(String texto) {
        ArrayList<Libro> resultados = new ArrayList<>();
        String buscado = texto.toLowerCase();
        for (Libro libro : libros) {
            if (libro.getAutor().toLowerCase().contains(buscado)) {
                resultados.add(libro);
            }
        }
        return resultados;
    }

    /** Devuelve los libros cuyo genero contiene el texto buscado (sin importar mayusculas). */
    public ArrayList<Libro> buscarPorGenero(String texto) {
        ArrayList<Libro> resultados = new ArrayList<>();
        String buscado = texto.toLowerCase();
        for (Libro libro : libros) {
            if (libro.getGenero().toLowerCase().contains(buscado)) {
                resultados.add(libro);
            }
        }
        return resultados;
    }

    /** Muestra una lista de libros en forma de tabla, o un aviso si esta vacia. */
    public static void mostrarLibros(ArrayList<Libro> lista) {
        if (lista.isEmpty()) {
            System.out.println("No hay libros para mostrar.");
            return;
        }
        System.out.println(String.format("%-48s | %-26s | %-16s | %s", "TITULO", "AUTOR", "GENERO", "AÑO"));
        System.out.println("-".repeat(102));
        for (Libro libro : lista) {
            System.out.println(libro);
        }
        System.out.println("Total: " + lista.size() + " libro(s).");
    }
}
