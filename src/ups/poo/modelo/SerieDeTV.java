/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ups.poo.modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author Steeve
 */
public class SerieDeTV extends ContenidoAudiovisual{
    private final List<Temporada> temporadas;
    
    public SerieDeTV(String titulo, int duracionEnMinutos, String genero){
        super(titulo, duracionEnMinutos, genero);
        this.temporadas = new ArrayList<>();
    }
    
    public SerieDeTV(int id, String titulo, int duracionEnMinutos, String genero){
        super(id, titulo, duracionEnMinutos, genero);
        this.temporadas = new ArrayList<>();
    }
    
    @Override
    public String obtenerTipo(){
        return "SerieDeTV";
    }
    
    public void agregarTemporada(Temporada temporada){
        if(temporada == null){
            throw new IllegalArgumentException("La temporada no puede ser nula.");
        }
        temporadas.add(temporada);
    }
    
    public List<Temporada> getTemporadas(){
        return Collections.unmodifiableList(temporadas);
    }
    
    public int getTotalTemporadas(){
        return temporadas.size();
    }
    
    @Override
    public String toString(){
        return String.format("%s | Total Temporadas: %d | Detalle: %s", super.toString(), getTotalTemporadas(), temporadas.isEmpty() ? "Ninguna" : temporadas);
    }
}
