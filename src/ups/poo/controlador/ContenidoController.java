/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ups.poo.controlador;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import ups.poo.modelo.Actor;
import ups.poo.modelo.ContenidoAudiovisual;
import ups.poo.modelo.Documental;
import ups.poo.modelo.Investigador;
import ups.poo.modelo.Pelicula;
import ups.poo.modelo.SerieDeTV;
import ups.poo.modelo.Temporada;
import ups.poo.persistencia.RepositorioContenido;
import ups.poo.vista.ConsolaVista;

/**
 *
 * @author Steeve
 */
public class ContenidoController {

    private final List<ContenidoAudiovisual> contenidos;
    private final RepositorioContenido repositorio;
    private final ConsolaVista vista;

    public ContenidoController(RepositorioContenido repositorio, ConsolaVista vista) {
        if (repositorio == null) {
            throw new IllegalArgumentException("El repositorio no puede ser nulo.");
        }
        this.repositorio = repositorio;
        this.vista = vista;
        this.contenidos = new ArrayList<>();
    }

    public void iniciar() {
        cargarDatosSilencioso();
        int opcion;
        do {
            opcion = vista.mostrarMenuPrincipal();
            procesarOpcion(opcion);
        } while (opcion != 0);
    }

    private void procesarOpcion(int opcion) {
        try {
            switch (opcion) {
                case 1:
                    registrarPelicula();
                    break;
                case 2:
                    registrarSerie();
                    break;
                case 3:
                    registrarDocumental();
                    break;
                case 4:
                    vista.mostrarContenidos(contenidos);
                    break;
                case 5:
                    guardarDatos();
                    vista.mostrarMensaje("Datos guardados correctamente en el archivo CSV.");
                    break;
                case 6:
                    cargarDatos();
                    vista.mostrarMensaje("Datos cargados desde el archivo CSV (" + contenidos.size() + " registros).");
                    break;
                case 0:
                    vista.mostrarMensaje("Saliendo del sistema...");
                    break;
                default:
                    vista.mostrarError("Opción no válida.");
            }
        } catch (IllegalArgumentException | IOException e) {
            vista.mostrarError(e.getMessage());
        }
    }

    private void registrarPelicula() {
        String titulo = vista.leerTexto("Título de la película: ");
        int duracion = vista.leerEntero("Duración en minutos: ");
        String genero = vista.leerTexto("Género: ");
        String estudio = vista.leerTexto("Estudio cinematográfico: ");

        Pelicula pelicula = new Pelicula(titulo, duracion, genero, estudio);
        while (vista.confirmarAccion("¿Desea agregar un actor a esta película?")) {
            String nombre = vista.leerTexto("  Nombre del actor: ");
            String nacionalidad = vista.leerTexto("  Nacionalidad: ");
            int edad = vista.leerEntero("  Edad: ");
            pelicula.agregarActor(new Actor(nombre, nacionalidad, edad));
        }
        agregarContenido(pelicula);
        vista.mostrarMensaje("Película registrada con éxito.");
    }

    private void registrarSerie() {
        String titulo = vista.leerTexto("Título de la serie: ");
        int duracion = vista.leerEntero("Duración promedio por episodio (min): ");
        String genero = vista.leerTexto("Género: ");

        SerieDeTV serie = new SerieDeTV(titulo, duracion, genero);
        while (vista.confirmarAccion("¿Desea agregar una temporada a esta serie?")) {
            int numero = vista.leerEntero("  Número de temporada: ");
            int episodios = vista.leerEntero("  Cantidad de episodios: ");
            serie.agregarTemporada(new Temporada(numero, episodios));
        }
        agregarContenido(serie);
        vista.mostrarMensaje("Serie de TV registrada con éxito.");
    }

    private void registrarDocumental() {
        String titulo = vista.leerTexto("Título del documental: ");
        int duracion = vista.leerEntero("Duración en minutos: ");
        String genero = vista.leerTexto("Género: ");
        String tema = vista.leerTexto("Tema principal: ");

        Documental documental = new Documental(titulo, duracion, genero, tema);
        while (vista.confirmarAccion("¿Desea agregar un investigador al documental?")) {
            String nombre = vista.leerTexto("  Nombre del investigador: ");
            String especialidad = vista.leerTexto("  Especialidad: ");
            String nacionalidad = vista.leerTexto("  Nacionalidad: ");
            documental.agregarInvestigador(new Investigador(nombre, especialidad, nacionalidad));
        }
        agregarContenido(documental);
        vista.mostrarMensaje("Documental registrado con éxito.");
    }

    public void agregarContenido(ContenidoAudiovisual contenido) {
        if (contenido == null) {
            throw new IllegalArgumentException("El contenido no puede ser nulo.");
        }
        contenidos.add(contenido);
    }

    public List<ContenidoAudiovisual> getContenidos() {
        return Collections.unmodifiableList(contenidos);
    }

    public void guardarDatos() throws IOException {
        repositorio.guardar(contenidos);
    }

    public void cargarDatos() throws IOException {
        List<ContenidoAudiovisual> cargados = repositorio.cargar();
        contenidos.clear();
        contenidos.addAll(cargados);
    }

    private void cargarDatosSilencioso() {
        try {
            cargarDatos();
            if (!contenidos.isEmpty()) {
                vista.mostrarMensaje("Se cargaron " + contenidos.size() + " registros previos desde el CSV.");
            }
        } catch (IOException e) {
            vista.mostrarError("No se pudieron cargar los datos iniciales: " + e.getMessage());
        }
    }
}
