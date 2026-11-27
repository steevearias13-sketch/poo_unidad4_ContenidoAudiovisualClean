/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ups.poo.modelo;

/**
 *
 * @author Steeve
 */
public class Temporada {
    private int numeroTemporada;
    private int cantidadEpisodios;
    
    public Temporada(int numeroTemporada, int cantidadEpisodios){
        setNumeroTemporada(numeroTemporada);
        setCantidadEpisodios(cantidadEpisodios);
    }
    
    public int getNumeroTemporada(){
        return numeroTemporada;
    }
    
    public final void setNumeroTemporada(int numeroTemporada){
        if(numeroTemporada <= 0){
            throw new IllegalArgumentException("El numero de temporada debe ser mayor a cero.");
        }
        this.numeroTemporada = numeroTemporada;
    }
    
    public int getCantidadEpisodios(){
        return cantidadEpisodios;
    }
    
    public final void setCantidadEpisodios(int cantidadEpisodios){
        if(cantidadEpisodios <= 0){
            throw new IllegalArgumentException("La cantidad de episodios debe ser mayor a cero.");
        }
        this.cantidadEpisodios = cantidadEpisodios;
    }
    
    @Override
    public String toString(){
        return String.format("Temporada %d (%d episodios)", numeroTemporada, cantidadEpisodios);
    }
}
