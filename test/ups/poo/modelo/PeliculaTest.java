/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package ups.poo.modelo;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Steeve
 */
public class PeliculaTest {

    @Test
    public void testCrearPeliculaYAgregarActores() {
        // Arrange
        Pelicula pelicula = new Pelicula("Inception", 148, "Ciencia Ficción", "Warner Bros");
        Actor actor = new Actor("Leonardo DiCaprio", "Estadounidense", 50);

        // Act
        pelicula.agregarActor(actor);

        // Assert
        assertEquals("Inception", pelicula.getTitulo());
        assertEquals(148, pelicula.getDuracionEnMinutos());
        assertEquals("Warner Bros", pelicula.getEstudio());
        assertEquals("Pelicula", pelicula.obtenerTipo());
        assertEquals(1, pelicula.getActores().size());
        assertEquals("Leonardo DiCaprio", pelicula.getActores().get(0).getNombre());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCrearPeliculaConTituloVacioLanzaExcepcion() {
        new Pelicula("", 120, "Acción", "Universal");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCrearPeliculaConDuracionNegativaLanzaExcepcion() {
        new Pelicula("Matrix", -10, "Sci-Fi", "Warner");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAgregarActorNuloLanzaExcepcion() {
        Pelicula pelicula = new Pelicula("Avatar", 162, "Aventura", "20th Century Fox");
        pelicula.agregarActor(null);
    }
}