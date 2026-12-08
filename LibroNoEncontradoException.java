/**
 * Excepción que se lanza cuando se busca un libro con un ISBN que no está registrado.
 */
public class LibroNoEncontradoException extends Exception {
    public LibroNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}