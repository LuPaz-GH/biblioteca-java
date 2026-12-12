
public class Libro {

    private String titulo;
    private String autor;
    private String genero;
    private int año;

    public Libro(String titulo, String autor, String genero, int año) {
        this.titulo = titulo;
        this.autor = autor;
        this.genero = genero;
        this.año = año;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public String getGenero() {
        return genero;
    }

    public int getAño() {
        return año;
    }

    @Override
    public String toString() {
        return String.format("%-48s | %-26s | %-16s | %d", titulo, autor, genero, año);
    }
}
