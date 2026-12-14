import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Guarda la coleccion de libros y ofrece las operaciones sobre ella:
 * cargar desde archivo, listar, buscar y exportar resultados.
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

            boolean errorColumnas = false;
            boolean errorCampos = false;
            boolean errorAño = false;

            while ((linea = lector.readLine()) != null) {

                if (linea.trim().isEmpty()) {
                    continue;
                }

                try {
                    String[] datos = linea.split(",");

                    if (datos.length != 4) {
                        errorColumnas = true;
                        continue;
                    }

                    String titulo = datos[0].trim();
                    String autor = datos[1].trim();
                    String genero = datos[2].trim();
                    int año = Integer.parseInt(datos[3].trim());

                    if (titulo.isEmpty() || autor.isEmpty() || genero.isEmpty()) {
                        errorCampos = true;
                        continue;
                    }

                    libros.add(new Libro(titulo, autor, genero, año));

                } catch (NumberFormatException e) {
                    errorAño = true;
                }
            }

            if (errorColumnas || errorCampos || errorAño) {
                System.out.println("===== AVISOS DE CARGA =====");

                if (errorColumnas) {
                    System.out.println("Se ignoraron líneas por cantidad incorrecta de datos.");
                }

                if (errorCampos) {
                    System.out.println("Se ignoraron líneas por contener campos vacíos.");
                }

                if (errorAño) {
                    System.out.println("Se ignoraron líneas por tener un año no válido.");
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("No se encontró el archivo '" + rutaArchivo + "'.");
            System.out.println("La biblioteca iniciará sin registros.");

        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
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

    /** Guarda el resultado de una busqueda en un archivo de texto (.txt). */
    public static boolean guardarResultadosEnArchivo(ArrayList<Libro> resultados, String criterio, String rutaArchivo) {
        if (resultados == null || resultados.isEmpty()) {
            System.out.println("No hay resultados para guardar.");
            return false;
        }

        String archivoFinal = rutaArchivo.trim().toLowerCase().endsWith(".txt")
                ? rutaArchivo.trim()
                : rutaArchivo.trim() + ".txt";

        try (BufferedWriter escritor = new BufferedWriter(new FileWriter(archivoFinal))) {
            escritor.write("===== RESULTADOS DE BUSQUEDA =====");
            escritor.newLine();
            escritor.write("Criterio: " + criterio);
            escritor.newLine();
            escritor.write(String.format("%-48s | %-26s | %-16s | %s", "TITULO", "AUTOR", "GENERO", "AÑO"));
            escritor.newLine();
            escritor.write("-".repeat(102));
            escritor.newLine();

            for (Libro libro : resultados) {
                escritor.write(libro.toString());
                escritor.newLine();
            }

            escritor.write("Total: " + resultados.size() + " libro(s).");
            escritor.newLine();

            System.out.println("Resultados guardados correctamente en '" + archivoFinal + "'.");
            return true;
        } catch (IOException e) {
            System.out.println("Error al guardar el archivo '" + archivoFinal + "': " + e.getMessage());
            return false;
        }
    }

    /** Lee y muestra por consola el contenido de un archivo de texto generado. */
    public static void mostrarArchivoGuardado(String rutaArchivo) {
        System.out.println();
        System.out.println("===== CONTENIDO DE " + rutaArchivo + " =====");
        try (BufferedReader lector = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            while ((linea = lector.readLine()) != null) {
                System.out.println(linea);
            }
        } catch (FileNotFoundException e) {
            System.out.println("No se encontró el archivo '" + rutaArchivo + "'.");
        } catch (IOException e) {
            System.out.println("Error al leer el archivo '" + rutaArchivo + "': " + e.getMessage());
        }
    }
}
