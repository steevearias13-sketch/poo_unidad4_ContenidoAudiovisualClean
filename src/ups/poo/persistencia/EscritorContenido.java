/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ups.poo.persistencia;

import java.io.IOException;
import java.util.List;
import ups.poo.modelo.ContenidoAudiovisual;

/**
 *
 * @author Steeve
 */
public interface EscritorContenido {
    void guardar(List<ContenidoAudiovisual> contenidos) throws IOException;
}
