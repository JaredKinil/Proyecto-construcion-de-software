/**
 * Pruebas unitarias de la clase Gestor.
 * Se ejecutan desde el main y cada prueba imprime [OK] si pasa.
 */
public class GestorTest {

    public static void main(String[] args) {
        // Se ejecutan todas las pruebas en orden
        try {
            testRegistrarLibroExitoso();
            testBuscarLibroPorIsbnExitoso();
            testBuscarLibroNoEncontradoLanzaExcepcion();
            testPrestarLibroExitoso();
            testPrestarLibroSinCopiasLanzaExcepcion();
            testPrestarLibroInexistenteLanzaExcepcion();

            System.out.println("TODAS LAS PRUEBAS PASARON CORRECTAMENTE.");
        } catch (LibroNoEncontradoException | LibroNoDisponibleException | AssertionError e) {
            // Si alguna prueba falla se muestra el mensaje del error
            System.err.println("FALLÓ UNA PRUEBA: " + e.getMessage());
        }
    }

    // Crea un gestor con dos libros: uno con 2 copias y otro sin copias
    private static Gestor crearGestorDePrueba() {
        Gestor gestor = new Gestor();
        gestor.registrarLibro(new Libro("111", "Java Basico", "Autor A", 2));
        gestor.registrarLibro(new Libro("222", "Estructuras de Datos", "Autor B", 0));
        return gestor;
    }

    // Prueba que los libros se registren correctamente
    private static void testRegistrarLibroExitoso() {
        Gestor gestor = crearGestorDePrueba();
        if (gestor.cantidadLibros() != 2 || gestor.obtenerLibros().size() != 2) {
            throw new AssertionError("Se esperaban 2 libros registrados");
        }
        System.out.println("[OK] testRegistrarLibroExitoso");
    }

    // Prueba que se encuentre un libro que sí existe
    private static void testBuscarLibroPorIsbnExitoso() throws LibroNoEncontradoException {
        Gestor gestor = crearGestorDePrueba();
        Libro encontrado = gestor.buscarPorIsbn("111");
        if (encontrado == null || !"Java Basico".equals(encontrado.getTitulo())) {
            throw new AssertionError("No se encontró el libro esperado con ISBN 111");
        }
        System.out.println("[OK] testBuscarLibroPorIsbnExitoso");
    }

    // Prueba que se lance la excepción al buscar un ISBN que no existe
    private static void testBuscarLibroNoEncontradoLanzaExcepcion() {
        Gestor gestor = crearGestorDePrueba();
        try {
            gestor.buscarPorIsbn("999");
            throw new AssertionError("Debió lanzar LibroNoEncontradoException");
        } catch (LibroNoEncontradoException e) {
            System.out.println("[OK] testBuscarLibroNoEncontradoLanzaExcepcion");
        }
    }

    // Prueba que al sacar una copia se descuente del libro
    private static void testPrestarLibroExitoso() throws LibroNoEncontradoException, LibroNoDisponibleException {
        Gestor gestor = crearGestorDePrueba();
        boolean prestado = gestor.prestarLibro("111");
        int copiasRestantes = gestor.buscarPorIsbn("111").getCopias();

        if (!prestado || copiasRestantes != 1) {
            throw new AssertionError("El préstamo no descontó la copia correctamente");
        }
        System.out.println("[OK] testPrestarLibroExitoso");
    }

    // Prueba que no se pueda sacar una copia de un libro sin existencias
    private static void testPrestarLibroSinCopiasLanzaExcepcion() throws LibroNoEncontradoException {
        Gestor gestor = crearGestorDePrueba();
        try {
            gestor.prestarLibro("222");
            throw new AssertionError("Debió lanzar LibroNoDisponibleException");
        } catch (LibroNoDisponibleException e) {
            System.out.println("[OK] testPrestarLibroSinCopiasLanzaExcepcion");
        }
    }

    // Prueba que no se pueda sacar una copia de un libro que no existe
    private static void testPrestarLibroInexistenteLanzaExcepcion() throws LibroNoDisponibleException {
        Gestor gestor = crearGestorDePrueba();
        try {
            gestor.prestarLibro("000");
            throw new AssertionError("Debió lanzar LibroNoEncontradoException");
        } catch (LibroNoEncontradoException e) {
            System.out.println("[OK] testPrestarLibroInexistenteLanzaExcepcion");
        }
    }
}