/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ups.poo.modelo;

/**
 *
 * @author Steeve
 */
public class Actor {
    private String nombre;
    private String nacionalidad;
    private int edad;
    
    public Actor(String nombre, String nacionalidad, int edad){
        setNombre(nombre);
        setNacionalidad(nacionalidad);
        setEdad(edad);
    }
    
    public String getNombre(){
        return nombre;
    }
    
    public final void setNombre(String nombre){
        if(nombre == null || nombre.trim().isEmpty()){
            throw new IllegalArgumentException("El nombre del actor es obligatorio.");
        }
        this.nombre = nombre.trim();
    }
    
    public String getNacionalidad(){
        return nacionalidad;
    }
    
    public final void setNacionalidad(String nacionalidad){
        if(nacionalidad == null || nacionalidad.trim().isEmpty()){
            throw new IllegalArgumentException("La nacionalidad es obligatoria.");
        }
        this.nacionalidad = nacionalidad.trim();
    }
    
    public int getEdad(){
        return edad;
    }
    
    public final void setEdad(int edad){
        if(edad < 0 || edad > 120){
            throw new IllegalArgumentException("La edad del actor no es valida.");
        }
        this.edad = edad;
    }
    
    @Override
    public String toString(){
        return String.format("%s (%s, %d años)", nombre, nacionalidad, edad);
    }
}
