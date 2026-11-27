/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ups.poo.vista;

import java.util.List;
import java.util.Scanner;
import ups.poo.modelo.ContenidoAudiovisual;

/**
 *
 * @author Steeve
 */
public class ConsolaVista {
    private final Scanner scanner;
    
    public ConsolaVista(){
        this.scanner = new Scanner(System.in);
    }
      
    public int mostrarMenuPrincipal(){
        System.out.println("---> SISTEMA DE CONTENIDO AUDIOVISUALES <---");
        System.out.println("1. Registrar Pelicula");
        System.out.println("2. Registrar Serie de TV");
        System.out.println("3. Registrar Documental");
        System.out.println("4. Listar contenidos registrados");
        System.out.println("5. Guardar contenidos en archivo CSV");
        System.out.println("6. Cargar contenidos desde archivo CSV");
        System.out.println("0. Salir");
        return leerEntero("Seleccione una opcion: ");
    }
    
    public String leerTexto(String mensaje){
        while(true){
            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim();
            if(!entrada.isEmpty()){
                return entrada;
            }
            mostrarError("El texto no puede estar vacio. Intente nuevamente.");
        }
    }
    
    public int leerEntero(String mensaje){
        while(true){
            System.out.print(mensaje);
            try{
                return Integer.parseInt(scanner.nextLine().trim());
            }catch(NumberFormatException e){
                mostrarError("Debe ingresar un numero entero valido.");
            }
        }
    }
    
    public boolean confirmarAccion(String mensaje){
        System.out.println(mensaje + " (s/n): ");
        String respuesta = scanner.nextLine().trim().toLowerCase();
        return respuesta.equals("s") || respuesta.equals("si");
    }
    
    public void mostrarContenidos(List<ContenidoAudiovisual> contenidos){
        System.out.println("---> LISTA DE CONTENIDOS AUDIOVISUALES <---");
        if(contenidos.isEmpty()){
            System.out.println("No hay contenidos registrados actualmente.");
            return;
        }
        for(ContenidoAudiovisual contenido : contenidos){
            System.out.println(contenido);
        }
    }
    
    public void mostrarMensaje(String mensaje){
        System.out.println("[INFO] " + mensaje);
    }
    
    public void mostrarError(String error){
        System.out.println("[ERROR] " + error);
    }
}
