import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Administra los libros de la librería: los registra, los busca por ISBN
 * y descuenta copias cuando se venden.
 */
public class Gestor {
    // Lista donde se guardan todos los libros registrados
    private final List<Libro> libros = new ArrayList<>();

    /**
     * Agrega un libro a la lista.
     *
     * @param libro libro que se va a registrar
     * @throws IllegalArgumentException si el libro es nulo
     */
    public void registrarLibro(Libro libro) {
        if (libro == null) {
            throw new IllegalArgumentException("El libro no puede ser nulo");
        }
        libros.add(libro);
    }

    /**
     * Busca un libro por su ISBN.
     *
     * @param isbn ISBN del libro que se busca
     * @return el libro encontrado
     * @throws LibroNoEncontradoException si no hay ningún libro con ese ISBN
     */
    public Libro buscarPorIsbn(String isbn) throws LibroNoEncontradoException {
        return buscarLibroInterno(isbn);
    }

    // Hace lo mismo que buscarPorIsbn()
    public Libro buscarLibroPorIsbn(String isbn) throws LibroNoEncontradoException {
        return buscarLibroInterno(isbn);
    }

    /**
     * Registra la salida de una copia del libro con el ISBN indicado.
     *
     * @param isbn ISBN del libro
     * @return true si se pudo descontar la copia
     * @throws LibroNoEncontradoException si el libro no existe
     * @throws LibroNoDisponibleException si el libro ya no tiene copias
     */
    public boolean prestarLibro(String isbn) throws LibroNoEncontradoException, LibroNoDisponibleException {
        Libro libro = buscarLibroInterno(isbn);
        libro.prestarCopia();
        return true;
    }

    /**
     * Regresa la lista de libros. Es de solo lectura para que no se pueda
     * modificar desde fuera de esta clase.
     *
     * @return lista de libros registrados
     */
    public List<Libro> obtenerLibros() {
        return Collections.unmodifiableList(libros);
    }

    // Hace lo mismo que obtenerLibros()
    public List<Libro> getListaLibros() {
        return obtenerLibros();
    }

    // Regresa cuántos libros hay registrados
    public int cantidadLibros() {
        return libros.size();
    }

    /**
     * Busca el libro en la lista. Lo usan los métodos de búsqueda y de venta
     * para no repetir el mismo ciclo.
     *
     * @param isbn ISBN del libro
     * @return el libro encontrado
     * @throws LibroNoEncontradoException si el ISBN viene vacío o no existe
     */
    private Libro buscarLibroInterno(String isbn) throws LibroNoEncontradoException {
        // Si el ISBN viene vacío no tiene caso buscarlo
        if (isbn == null || isbn.isBlank()) {
            throw new LibroNoEncontradoException("Libro no encontrado con ISBN: " + isbn);
        }
        // Se recorre la lista hasta encontrar el ISBN
        for (Libro libro : libros) {
            if (Objects.equals(libro.getIsbn(), isbn)) {
                return libro;
            }
        }
        // Si termina el ciclo es porque no se encontró
        throw new LibroNoEncontradoException("Libro no encontrado con ISBN: " + isbn);
    }
}