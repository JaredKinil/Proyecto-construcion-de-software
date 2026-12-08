/**
 * Excepción que se lanza cuando se quiere sacar una copia de un libro que ya no tiene existencias.
 */
public class LibroNoDisponibleException extends Exception {
    public LibroNoDisponibleException(String mensaje) {
        super(mensaje);
    }
}