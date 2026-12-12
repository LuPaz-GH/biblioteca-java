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
                    mostrarResultados(biblioteca.buscarPorAutor(autor));
                    break;
                case 3:
                    String genero = pedirTexto(scanner, "Ingrese el genero: ");
                    mostrarResultados(biblioteca.buscarPorGenero(genero));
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

    private static void mostrarResultados(ArrayList<Libro> resultados) {
        if (resultados.isEmpty()) {
            System.out.println("No se encontraron libros con ese criterio.");
        } else {
            Biblioteca.mostrarLibros(resultados);
        }
    }
}
