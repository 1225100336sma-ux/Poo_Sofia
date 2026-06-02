package utng.gtid232.sma.principios;

public class Libro {
private String isbn;
    private String titulo;
    private String autor;
    private int anio;
    private boolean disponible = true;
    private int numPaginas;

    private static int totalLibros = 0;

    public Libro(String isbn, String titulo, String autor, int anio, int numPaginas) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        setAnio(anio);
        this.numPaginas = numPaginas;
        totalLibros++;
    }

    public Libro(String isbn, String titulo, String autor) {
        this(isbn, titulo, autor, 0, 0);
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getAnio() {
        return anio;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public int getNumPaginas() {
        return numPaginas;
    }

    public static int getTotalLibros() {
        return totalLibros;
    }

    public void setAnio(int anio) {
        if (anio == 0 || (anio >= 1450 && anio <= 2025)) {
            this.anio = anio;
        } else {
            throw new IllegalArgumentException("Año inválido");
        }
    }

    public void prestar() {
        if (!disponible) {
            throw new IllegalStateException("El libro ya está prestado");
        }
        disponible = false;
    }

    public void devolver() {
        disponible = true;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s por %s (%d) - %s",
                isbn,
                titulo,
                autor,
                anio,
                disponible ? "disponible" : "no disponible");
    }
}
