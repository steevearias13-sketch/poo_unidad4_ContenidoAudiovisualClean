/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ups.poo.modelo;

/**
 *
 * @author Steeve
 */
public abstract class ContenidoAudiovisual {
    private static int contadorId = 1;
    private final int id;
    private String titulo;
    private int duracionEnMinutos;
    private String genero;
    
    public ContenidoAudiovisual(String titulo, int duracionEnMinutos, String genero){
     this.id = contadorId++;
     setTitulo(titulo);
     setDuracionEnMinutos(duracionEnMinutos);
     setGenero(genero);
    }
    
    public ContenidoAudiovisual(int id, String titulo, int duracionEnMinutos, String genero){
        this.id = id;
        if(id >= contadorId){
            contadorId = id + 1;
        }
        setTitulo(titulo);
        setDuracionEnMinutos(duracionEnMinutos);
        setGenero(genero);
    }
    
    public abstract String obtenerTipo();
        
        public int getId(){
            return id;
        }
        
        public String getTitulo(){
            return titulo;
        }
        
        public final void setTitulo(String titulo){
            if(titulo == null || titulo.trim().isEmpty()){
                throw new IllegalArgumentException("El titulo no puede estar vacio.");
            }
            this.titulo = titulo.trim();
        }
        
        public int getDuracionEnMinutos(){
            return duracionEnMinutos;
        }
        
        public final void setDuracionEnMinutos(int duracionEnMinutos){
            if(duracionEnMinutos <= 0){
                throw new IllegalArgumentException("La duracion debe ser mayor a cero.");
            }
            this.duracionEnMinutos = duracionEnMinutos;
        }
        
        public String getGenero(){
            return genero;
        }
        
        public final void setGenero(String genero){
            if(genero == null || genero.trim().isEmpty()){
                throw new IllegalArgumentException("El genero no puede estar vacio.");
            }
            this.genero = genero.trim();
        }
        
        public static void reiniciarContador(){
            contadorId = 1;
        }
        
        @Override
        public String toString(){
            return String.format("[%s] ID: %s | Duracion: %d min | Genero: %s", obtenerTipo(), id, titulo, duracionEnMinutos, genero);
        }
}
