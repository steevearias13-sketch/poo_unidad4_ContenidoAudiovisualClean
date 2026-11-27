/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ups.poo.controlador;

/**
 *
 * @author Steeve
 */
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import ups.poo.modelo.ContenidoAudiovisual;
import ups.poo.modelo.Pelicula;
import ups.poo.modelo.SerieDeTV;
import ups.poo.persistencia.RepositorioContenido;
import static org.junit.Assert.*;

public class ContenidoControllerTest {

    private static class RepositorioEnMemoria implements RepositorioContenido {
        private final List<ContenidoAudiovisual> almacenamiento = new ArrayList<>();

        @Override
        public void guardar(List<ContenidoAudiovisual> contenidos) {
            almacenamiento.clear();
            almacenamiento.addAll(contenidos);
        }

        @Override
        public List<ContenidoAudiovisual> cargar() {
            return new ArrayList<>(almacenamiento);
        }
    }

    @Test
    public void testAgregarGuardarYCargarContenidos() throws IOException {
        // Arrange
        RepositorioContenido repositorioFalso = new RepositorioEnMemoria();
        ContenidoController controlador = new ContenidoController(repositorioFalso, null);
        Pelicula pelicula = new Pelicula("Interstellar", 169, "Sci-Fi", "Paramount");
        SerieDeTV serie = new SerieDeTV("Chernobyl", 60, "Drama");

        // Act
        controlador.agregarContenido(pelicula);
        controlador.agregarContenido(serie);
        controlador.guardarDatos();

        ContenidoController nuevoControlador = new ContenidoController(repositorioFalso, null);
        nuevoControlador.cargarDatos();

        // Assert
        assertEquals(2, nuevoControlador.getContenidos().size());
        assertEquals("Interstellar", nuevoControlador.getContenidos().get(0).getTitulo());
        assertEquals("Chernobyl", nuevoControlador.getContenidos().get(1).getTitulo());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCrearControladorConRepositorioNuloLanzaExcepcion() {
        new ContenidoController(null, null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAgregarContenidoNuloLanzaExcepcion() {
        ContenidoController controlador = new ContenidoController(new RepositorioEnMemoria(), null);
        controlador.agregarContenido(null);
    }
}