import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GestorTest {

    private Gestor gestor;

    @BeforeEach
    void setUp() {
        gestor = new Gestor();
    }

    @Test
    @DisplayName("Prueba 1: Registrar un libro exitosamente en el inventario")
    void testRegistrarLibroExitoso() {
        Libro libro = new Libro("12345", "Cien Años de Soledad", "Gabriel García Márquez", 3);
        gestor.registrarLibro(libro);

        assertEquals(1, gestor.getListaLibros().size());
        assertEquals("Cien Años de Soledad", gestor.getListaLibros().get(0).getTitulo());
    }

    @Test
    @DisplayName("Prueba 2: Buscar un libro existente por su ISBN")
    void testBuscarLibroPorIsbnExitoso() throws LibroNoEncontradoException {
        Libro libro = new Libro("98765", "El Principito", "Antoine de Saint-Exupéry", 5);
        gestor.registrarLibro(libro);

        Libro encontrado = gestor.buscarLibroPorIsbn("98765");
        assertNotNull(encontrado);
        assertEquals("El Principito", encontrado.getTitulo());
    }

    @Test
    @DisplayName("Prueba 3: Lanzar LibroNoEncontradoException cuando el ISBN no existe")
    void testBuscarLibroNoEncontradoLanzaExcepcion() {
        LibroNoEncontradoException excepcion = assertThrows(
            LibroNoEncontradoException.class,
            () -> gestor.buscarLibroPorIsbn("00000")
        );
        assertTrue(excepcion.getMessage().contains("no existe"));
    }

    @Test
    @DisplayName("Prueba 4: Descontar copias correctamente al realizar un préstamo")
    void testPrestarLibroExitoso() throws LibroNoEncontradoException, LibroNoDisponibleException {
        Libro libro = new Libro("11111", "Don Quijote", "Miguel de Cervantes", 2);
        gestor.registrarLibro(libro);

        gestor.prestarLibro("11111");

        assertEquals(1, libro.getCopias());
    }

    @Test
    @DisplayName("Prueba 5: Lanzar LibroNoDisponibleException si no hay copias disponibles")
    void testPrestarLibroSinCopiasLanzaExcepcion() {
        Libro libro = new Libro("22222", "Rayuela", "Julio Cortázar", 0);
        gestor.registrarLibro(libro);

        assertThrows(
            LibroNoDisponibleException.class,
            () -> gestor.prestarLibro("22222")
        );
    }
}