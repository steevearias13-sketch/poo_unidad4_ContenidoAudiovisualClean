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
public class Documental extends ContenidoAudiovisual{
    private String tema;
    private final List<Investigador> investigadores;
    
    public Documental(String titulo, int duracionEnMinutos, String genero, String tema){
        super(titulo, duracionEnMinutos, genero);
        setTema(tema);
        this.investigadores = new ArrayList<>();
    }
    
    public Documental(int id, String titulo, int duracionEnMinutos, String genero, String tema){
        super(id, titulo, duracionEnMinutos, genero);
        setTema(tema);
        this.investigadores = new ArrayList<>();
    }
    
    @Override
    public String obtenerTipo(){
        return "Documental";
    }
    
    public String getTema(){
        return tema;
    }
    
    public final void setTema(String tema){
        if(tema == null || tema.trim().isEmpty()){
            throw new IllegalArgumentException("El tema del documental es obligatorio.");
        }
        this.tema = tema.trim();
    }
    
    public void agregarInvestigador(Investigador investigador){
        if(investigador == null){
            throw new IllegalArgumentException("El investigador no puede ser nulo.");
        }
        investigadores.add(investigador);
    }
    
    public List<Investigador> getInvestigadores(){
        return Collections.unmodifiableList(investigadores);
    }
    
    @Override
    public String toString(){
        return String.format("%s | Tema: %s | Investigadores: %s", super.toString(), tema, investigadores.isEmpty() ? "Ninguno" : investigadores);
    }
}
