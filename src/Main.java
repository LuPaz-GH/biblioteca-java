import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();
        biblioteca.cargarDesdeArchivo("libros.csv");

        int opcion = 0;
        do {
            System.out.println();
            System.out.println("===== BIBLIOTECA =====");
            System.out.println("1. Listar todos los libros");
            System.out.println("2. Buscar libros por autor");
            System.out.println("3. Buscar libros por genero");
            System.out.println("4. Salir");
            System.out.print("Elija una opcion: ");

            String entrada = scanner.nextLine();
            try {
                opcion = Integer.parseInt(entrada.trim());
            } catch (NumberFormatException e) {
                opcion = 0; // forzamos el mensaje de opcion invalida
            }

            switch (opcion) {
                case 1:
                    Biblioteca.mostrarLibros(biblioteca.getLibros());
                    break;
                case 2:
                    String autor = pedirTexto(scanner, "Ingrese el autor (o parte del nombre): ");
                    ArrayList<Libro> porAutor = biblioteca.buscarPorAutor(autor);
                    procesarResultadosBusqueda(scanner, porAutor, "Autor: " + autor, autor);
                    break;
                case 3:
                    String genero = pedirTexto(scanner, "Ingrese el genero: ");
                    ArrayList<Libro> porGenero = biblioteca.buscarPorGenero(genero);
                    procesarResultadosBusqueda(scanner, porGenero, "Genero: " + genero, genero);
                    break;
                case 4:
                    System.out.println("Hasta luego!");
                    break;
                default:
                    System.out.println("Opcion invalida. Ingrese un numero del 1 al 4.");
            }

            // Pausa para que el usuario pueda leer el resultado antes de volver al menu
            if (opcion != 4) {
                System.out.println();
                System.out.print("Presione Enter para volver al menu...");
                scanner.nextLine();
            }
        } while (opcion != 4);

        scanner.close();
    }

    /**
     * Pide un texto al usuario y lo vuelve a pedir mientras este vacio.
     * Asi evitamos hacer busquedas vacias (punto 6: validaciones).
     */
    private static String pedirTexto(Scanner scanner, String mensaje) {
        String texto;
        do {
            System.out.print(mensaje);
            texto = scanner.nextLine().trim();
            if (texto.isEmpty()) {
                System.out.println("La busqueda no puede estar vacia. Intente de nuevo.");
            }
        } while (texto.isEmpty());
        return texto;
    }

    private static void procesarResultadosBusqueda(Scanner scanner, ArrayList<Libro> resultados, String criterio, String termino) {
        if (resultados.isEmpty()) {
            System.out.println("No se encontraron libros con ese criterio.");
            return;
        }

        Biblioteca.mostrarLibros(resultados);

        System.out.println();
        System.out.print("¿Desea guardar estos resultados en un archivo .txt? (s/n): ");
        String respuesta = scanner.nextLine().trim().toLowerCase();

        if (respuesta.equals("s") || respuesta.equals("si") || respuesta.equals("sí")) {
            String nombreSugerido = generarNombreArchivo(termino);
            System.out.print("Nombre del archivo [" + nombreSugerido + "]: ");
            String nombreIngresado = scanner.nextLine().trim();
            String archivoElegido = nombreIngresado.isEmpty() ? nombreSugerido : nombreIngresado;

            boolean guardado = Biblioteca.guardarResultadosEnArchivo(resultados, criterio, archivoElegido);
            if (guardado) {
                String archivoFinal = archivoElegido.toLowerCase().endsWith(".txt")
                        ? archivoElegido
                        : archivoElegido + ".txt";
                Biblioteca.mostrarArchivoGuardado(archivoFinal);
            }
        }
    }

    private static String generarNombreArchivo(String termino) {
        String limpio = termino.toLowerCase()
                .replaceAll("[áàäâ]", "a")
                .replaceAll("[éèëê]", "e")
                .replaceAll("[íìïî]", "i")
                .replaceAll("[óòöô]", "o")
                .replaceAll("[úùüû]", "u")
                .replaceAll("[^a-z0-9]+", "_")
                .replaceAll("^_+|_+$", "");

        if (limpio.isEmpty()) {
            limpio = "busqueda";
        }
        return "resultados_" + limpio + ".txt";
    }
}
