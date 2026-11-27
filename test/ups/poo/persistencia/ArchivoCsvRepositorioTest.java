/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ups.poo.persistencia;

/**
 *
 * @author Steeve
 */
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;
import ups.poo.modelo.Actor;
import ups.poo.modelo.ContenidoAudiovisual;
import ups.poo.modelo.Documental;
import ups.poo.modelo.Investigador;
import ups.poo.modelo.Pelicula;
import ups.poo.modelo.SerieDeTV;
import ups.poo.modelo.Temporada;
import static org.junit.Assert.*;

public class ArchivoCsvRepositorioTest {

    @Rule
    public TemporaryFolder carpetaTemporal = new TemporaryFolder();

    @Test
    public void testGuardarYCargarContenidosCompletos() throws IOException {
        // Arrange
        File archivoPrueba = carpetaTemporal.newFile("contenidos_test.csv");
        ArchivoCsvRepositorio repositorio = new ArchivoCsvRepositorio(archivoPrueba.getAbsolutePath());

        Pelicula pelicula = new Pelicula(1, "Inception", 148, "Sci-Fi", "Warner Bros");
        pelicula.agregarActor(new Actor("Leonardo DiCaprio", "Estadounidense", 50));

        SerieDeTV serie = new SerieDeTV(2, "Dark", 55, "Suspenso");
        serie.agregarTemporada(new Temporada(1, 10));

        Documental documental = new Documental(3, "Cosmos", 45, "Ciencia", "Astronomía");
        documental.agregarInvestigador(new Investigador("Carl Sagan", "Astrofísica", "Estadounidense"));

        // Act
        repositorio.guardar(Arrays.asList(pelicula, serie, documental));
        List<ContenidoAudiovisual> cargados = repositorio.cargar();

        // Assert
        assertEquals(3, cargados.size());

        Pelicula peliculaCargada = (Pelicula) cargados.get(0);
        assertEquals("Inception", peliculaCargada.getTitulo());
        assertEquals(1, peliculaCargada.getActores().size());
        assertEquals("Leonardo DiCaprio", peliculaCargada.getActores().get(0).getNombre());

        SerieDeTV serieCargada = (SerieDeTV) cargados.get(1);
        assertEquals(1, serieCargada.getTotalTemporadas());
        assertEquals(10, serieCargada.getTemporadas().get(0).getCantidadEpisodios());

        Documental documentalCargado = (Documental) cargados.get(2);
        assertEquals("Astronomía", documentalCargado.getTema());
        assertEquals("Carl Sagan", documentalCargado.getInvestigadores().get(0).getNombre());
    }

    @Test
    public void testCargarArchivoInexistenteRetornaListaVacia() throws IOException {
        File rutaInexistente = new File(carpetaTemporal.getRoot(), "no_existe.csv");
        ArchivoCsvRepositorio repositorio = new ArchivoCsvRepositorio(rutaInexistente.getAbsolutePath());

        List<ContenidoAudiovisual> resultado = repositorio.cargar();

        assertTrue(resultado.isEmpty());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testRutaVaciaLanzaExcepcion() {
        new ArchivoCsvRepositorio("   ");
    }
}