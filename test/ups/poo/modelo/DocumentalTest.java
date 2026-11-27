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
public class DocumentalTest {

    @Test
    public void testCrearDocumentalYAgregarInvestigador() {
        Documental documental = new Documental("Cosmos", 45, "Ciencia", "Astronomía");
        Investigador investigador = new Investigador("Carl Sagan", "Astrofísica", "Estadounidense");

        documental.agregarInvestigador(investigador);

        assertEquals("Cosmos", documental.getTitulo());
        assertEquals("Astronomía", documental.getTema());
        assertEquals("Documental", documental.obtenerTipo());
        assertEquals(1, documental.getInvestigadores().size());
        assertEquals("Carl Sagan", documental.getInvestigadores().get(0).getNombre());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCrearDocumentalConTemaVacioLanzaExcepcion() {
        new Documental("Planeta Tierra", 50, "Naturaleza", "");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCrearInvestigadorConEspecialidadVaciaLanzaExcepcion() {
        new Investigador("Jane Goodall", "", "Británica");
    }
}