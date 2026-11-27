/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ups.poo.modelo;

/**
 *
 * @author Steeve
 */
public class Investigador {
    private String nombre;
    private String especialidad;
    private String nacionalidad;
    
    public Investigador(String nombre, String especialidad, String nacionalidad){
        setNombre(nombre);
        setEspecialidad(especialidad);
        setNacionalidad(nacionalidad);
    }
    
    public String getNombre(){
        return nombre;
    }
    
    public final void setNombre(String nombre){
        if(nombre == null || nombre.trim().isEmpty()){
            throw new IllegalArgumentException("El nombre del investigador es obligatorio.");
        }
        this.nombre = nombre.trim();
    }
    
    public String getEspecialidad(){
        return especialidad;
    }
    
    public final void setEspecialidad(String especialidad){
        if(especialidad == null || especialidad.trim().isEmpty()){
            throw new IllegalArgumentException("La especialidad es obligatoria.");
        }
        this.especialidad = especialidad.trim();
    }
     
    public String getNacionalidad(){
        return nacionalidad;
    }
    
    public final void setNacionalidad(String nacionalidad){
        if (nacionalidad == null || nacionalidad.trim().isEmpty()){
            throw new IllegalArgumentException("La nacionalidad es obligatoria.");
        }
        this.nacionalidad = nacionalidad.trim();
    }
    
    @Override
    public String toString(){
        return String.format("%s - Esp: %s (%s)", nombre, especialidad, nacionalidad);
    }
}
