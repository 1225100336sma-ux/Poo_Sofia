package utng.gtid232.sma.principios;

import java.util.ArrayList;
public class Catalogo {
    
    private ArrayList<Libro> libros;

    public Catalogo() {
        libros = new ArrayList<>();
    }

    public void agregarLibro(Libro libro) {
        libros.add(libro);
    }

    public Libro buscarPorIsbn(String isbn) {
        for (Libro libro : libros) {
            if (libro.getIsbn().equals(isbn)) {
                return libro;
            }
        }
        return null;
    }

    public ArrayList<Libro> buscarPorAutor(String autor) {
        ArrayList<Libro> resultado = new ArrayList<>();

        for (Libro libro : libros) {
            if (libro.getAutor().equalsIgnoreCase(autor)) {
                resultado.add(libro);
            }
        }

        return resultado;
    }

    public ArrayList<Libro> listarDisponibles() {
        ArrayList<Libro> disponibles = new ArrayList<>();

        for (Libro libro : libros) {
            if (libro.isDisponible()) {
                disponibles.add(libro);
            }
        }

        return disponibles;
    }

    public int contarDisponibles() {
        return listarDisponibles().size();
    }

    @Override
    public String toString() {
        return "Catalogo: " + libros.size()
                + " libros, "
                + contarDisponibles()
                + " disponibles";
    }
}
