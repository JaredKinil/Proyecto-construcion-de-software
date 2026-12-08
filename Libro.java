import java.util.Objects;

/**
 * Representa un libro del inventario de la librería.
 * Guarda su ISBN, título, autor y el número de copias disponibles.
 */
public class Libro {
    // El ISBN, el título y el autor no cambian después de crear el libro
    private final String isbn;
    private final String titulo;
    private final String autor;
    private int copias;

    /**
     * Crea un libro nuevo revisando que sus datos sean válidos.
     *
     * @param isbn código ISBN del libro
     * @param titulo título del libro
     * @param autor autor del libro
     * @param copias número de copias disponibles
     * @throws IllegalArgumentException si algún dato está vacío o las copias son negativas
     */
    public Libro(String isbn, String titulo, String autor, int copias) {
        // Validaciones antes de guardar los datos
        if (isbn == null || isbn.isBlank()) {
            throw new IllegalArgumentException("El ISBN no puede estar vacío");
        }
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("El título no puede estar vacío");
        }
        if (autor == null || autor.isBlank()) {
            throw new IllegalArgumentException("El autor no puede estar vacío");
        }
        if (copias < 0) {
            throw new IllegalArgumentException("Las copias no pueden ser negativas");
        }

        // Si todo está bien, se guardan los datos
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.copias = copias;
    }

    // Métodos para obtener los datos del libro
    public String getIsbn() {
        return isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getCopias() {
        return copias;
    }

    /**
     * Cambia el número de copias del libro.
     *
     * @param copias nuevo número de copias
     * @throws IllegalArgumentException si el número es negativo
     */
    public void setCopias(int copias) {
        if (copias < 0) {
            throw new IllegalArgumentException("Las copias no pueden ser negativas");
        }
        this.copias = copias;
    }

    /**
     * Saca una copia del libro, por ejemplo cuando se vende.
     *
     * @throws LibroNoDisponibleException si ya no quedan copias
     */
    public void prestarCopia() throws LibroNoDisponibleException {
        if (copias <= 0) {
            throw new LibroNoDisponibleException("No hay copias disponibles");
        }
        copias--;
    }

    // Dos libros son iguales si tienen el mismo ISBN
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Libro libro)) return false;
        return Objects.equals(isbn, libro.isbn);
    }

    // El hashCode también se calcula con el ISBN, igual que en equals
    @Override
    public int hashCode() {
        return Objects.hash(isbn);
    }
}