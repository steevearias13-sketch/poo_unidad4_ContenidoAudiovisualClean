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
public class SerieDeTVTest {

    @Test
    public void testCrearSerieSinTemporadasCasoLimite() {
        SerieDeTV serie = new SerieDeTV("Dark", 55, "Suspenso");

        assertEquals("Dark", serie.getTitulo());
        assertEquals("SerieDeTV", serie.obtenerTipo());
        assertEquals(0, serie.getTotalTemporadas());
    }

    @Test
    public void testAgregarTemporadasIncrementaTotal() {
        SerieDeTV serie = new SerieDeTV("Breaking Bad", 47, "Drama");
        serie.agregarTemporada(new Temporada(1, 7));
        serie.agregarTemporada(new Temporada(2, 13));

        assertEquals(2, serie.getTotalTemporadas());
        assertEquals(13, serie.getTemporadas().get(1).getCantidadEpisodios());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAgregarTemporadaNulaLanzaExcepcion() {
        SerieDeTV serie = new SerieDeTV("Lost", 42, "Misterio");
        serie.agregarTemporada(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCrearTemporadaConNumeroCeroLanzaExcepcion() {
        new Temporada(0, 10);
    }
}