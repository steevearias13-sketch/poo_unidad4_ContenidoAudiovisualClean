/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ups.poo;

import ups.poo.controlador.ContenidoController;
import ups.poo.persistencia.ArchivoCsvRepositorio;
import ups.poo.persistencia.RepositorioContenido;
import ups.poo.vista.ConsolaVista;

/**
 *
 * @author Steeve
 */
public class Main {
    public static void main(String[] args) {
        RepositorioContenido repositorio = new ArchivoCsvRepositorio("datos/contenidos.csv");
        ConsolaVista vista = new ConsolaVista();
        ContenidoController controlador = new ContenidoController(repositorio, vista);

        controlador.iniciar();
    }
}