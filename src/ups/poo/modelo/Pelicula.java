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
public class Pelicula extends ContenidoAudiovisual {
    private String estudio;
    private final List<Actor> actores;
    
    public Pelicula(String titulo, int duracionEnMinutos, String genero, String estudio){
        super(titulo, duracionEnMinutos, genero);
        setEstudio(estudio);
        this.actores = new ArrayList<>();
    }
    
    public Pelicula(int id, String titulo, int duracionEnMinutos, String genero, String estudio){
        super(id, titulo, duracionEnMinutos, genero);
        setEstudio(estudio);
        this.actores = new ArrayList<>();
    }
    
    @Override
    public String obtenerTipo(){
        return "Pelicula";
    }
    
    public String getEstudio(){
        return estudio;
    }
    
    public final void setEstudio(String estudio){
        if(estudio == null || estudio.trim().isEmpty()){
            throw new IllegalArgumentException("El estudio cinematografico es obligatorio.");
        }
        this.estudio = estudio.trim();
    }
    
    public void agregarActor(Actor actor){
        if(actor == null){
            throw new IllegalArgumentException("El actor no puede ser nulo.");
        }
        actores.add(actor);
    } 
    
    public List<Actor> getActores(){
        return Collections.unmodifiableList(actores);
    }
    
    @Override
    public String toString(){
        return String.format("%s | Estudio %s | Actores %s", super.toString(), estudio, actores.isEmpty() ? "Ninguno" : actores);
    }
}
