import java.util.ArrayList;
import java.util.List;

public class Gestor {
    private final List<Libro> listaLibros = new ArrayList<>();

    public void registrarLibro(Libro libro) {
        listaLibros.add(libro);
    }

    public Libro buscarLibroPorIsbn(String isbn) throws LibroNoEncontradoException {
        for (Libro l : listaLibros) {
            if (l.getIsbn().equals(isbn)) {
                return l;
            }
        }
        throw new LibroNoEncontradoException("El libro con ISBN " + isbn + " no existe.");
    }

    public void prestarLibro(String isbn) throws LibroNoEncontradoException, LibroNoDisponibleException {
        Libro libro = buscarLibroPorIsbn(isbn);
        if (libro.getCopias() <= 0) {
            throw new LibroNoDisponibleException("No hay copias disponibles para el libro: " + libro.getTitulo());
        }
        libro.setCopias(libro.getCopias() - 1);
    }

    public List<Libro> getListaLibros() {
        return listaLibros;
    }
    public int obtenerCantidadLibrosRegistrados() {
    return listaLibros.size();
}
}