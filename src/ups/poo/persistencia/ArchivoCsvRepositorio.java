/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ups.poo.persistencia;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import ups.poo.modelo.Actor;
import ups.poo.modelo.ContenidoAudiovisual;
import ups.poo.modelo.Documental;
import ups.poo.modelo.Investigador;
import ups.poo.modelo.Pelicula;
import ups.poo.modelo.SerieDeTV;
import ups.poo.modelo.Temporada;

/**
 *
 * @author Steeve
 */
public class ArchivoCsvRepositorio implements RepositorioContenido {

    // Agrego los atributos como constantes
    private static final String ENCABEZADO = "TIPO,ID,TITULO,DURACION,GENERO,ATRIBUTO_EXTRA,RELACIONES";
    private static final String SEPARADOR_COLUMNA = ",";
    private static final String SEPARADOR_ITEM_REGEX = "\\|";
    private static final String UNIR_ITEM = "|";
    private static final String SEPARADOR_CAMPO = ":";
    private static final String SIN_RELACIONES = "NONE";

    private final Path rutaArchivo;

    public ArchivoCsvRepositorio(String rutaArchivo) {
        if (rutaArchivo == null || rutaArchivo.trim().isEmpty()) {
            throw new IllegalArgumentException("La ruta del archivo CSV es obligatoria.");
        }
        this.rutaArchivo = Paths.get(rutaArchivo);
    }

    @Override
    public void guardar(List<ContenidoAudiovisual> contenidos) throws IOException {
        if (contenidos == null) {
            throw new IllegalArgumentException("La lista de contenidos no puede ser nula");
        }
        if (rutaArchivo.getParent() != null) {
            Files.createDirectories(rutaArchivo.getParent());
        }

        try (BufferedWriter writer = Files.newBufferedWriter(rutaArchivo, StandardCharsets.UTF_8)) {
            writer.write(ENCABEZADO);
            writer.newLine();
            for (ContenidoAudiovisual contenido : contenidos) {
                writer.write(convertirACsv(contenido));
                writer.newLine();
            }
        }
    }

    @Override
    public List<ContenidoAudiovisual> cargar() throws IOException {
        List<ContenidoAudiovisual> contenidos = new ArrayList<>();
        if (!Files.exists(rutaArchivo)) {
            return contenidos;
        }

        try (BufferedReader reader = Files.newBufferedReader(rutaArchivo, StandardCharsets.UTF_8)) {
            String linea = reader.readLine();
            if (linea == null) {
                return contenidos;
            }
            while ((linea = reader.readLine()) != null) {
                if (!linea.trim().isEmpty()) {
                    contenidos.add(parsearLinea(linea));
                }
            }
        }
        return contenidos;
    }

    private String convertirACsv(ContenidoAudiovisual contenido) {
        String tipo = contenido.obtenerTipo();
        int id = contenido.getId();
        String titulo = limpiarTexto(contenido.getTitulo());
        int duracion = contenido.getDuracionEnMinutos();
        String genero = limpiarTexto(contenido.getGenero());
        String extra = "N/A";
        String relaciones = SIN_RELACIONES;

        if (contenido instanceof Pelicula) {
            Pelicula pelicula = (Pelicula) contenido;
            extra = limpiarTexto(pelicula.getEstudio());
            relaciones = formatearActores(pelicula.getActores());
        } else if (contenido instanceof SerieDeTV) {
            SerieDeTV serie = (SerieDeTV) contenido;
            relaciones = formatearTemporadas(serie.getTemporadas());
        } else if (contenido instanceof Documental) {
            Documental documental = (Documental) contenido;
            extra = limpiarTexto(documental.getTema());
            relaciones = formatearInvestigadores(documental.getInvestigadores());
        } else {
            throw new IllegalArgumentException("Tipo de contenido no soportado: " + tipo);
        }

        return String.join(SEPARADOR_COLUMNA,
                tipo, String.valueOf(id), titulo, String.valueOf(duracion), genero, extra, relaciones);
    }

    private String formatearActores(List<Actor> actores) {
        if (actores.isEmpty()) {
            return SIN_RELACIONES;
        }
        return actores.stream()
                .map(a -> limpiarTexto(a.getNombre()) + SEPARADOR_CAMPO
                + limpiarTexto(a.getNacionalidad()) + SEPARADOR_CAMPO + a.getEdad())
                .collect(Collectors.joining(UNIR_ITEM));
    }

    private String formatearTemporadas(List<Temporada> temporadas) {
        if (temporadas.isEmpty()) {
            return SIN_RELACIONES;
        }
        return temporadas.stream()
                .map(t -> t.getNumeroTemporada() + SEPARADOR_CAMPO + t.getCantidadEpisodios())
                .collect(Collectors.joining(UNIR_ITEM));
    }

    private String formatearInvestigadores(List<Investigador> investigadores) {
        if (investigadores.isEmpty()) {
            return SIN_RELACIONES;
        }
        return investigadores.stream()
                .map(i -> limpiarTexto(i.getNombre()) + SEPARADOR_CAMPO
                + limpiarTexto(i.getEspecialidad()) + SEPARADOR_CAMPO
                + limpiarTexto(i.getNacionalidad()))
                .collect(Collectors.joining(UNIR_ITEM));
    }

    private ContenidoAudiovisual parsearLinea(String linea) throws IOException {
        String[] partes = linea.split(SEPARADOR_COLUMNA, -1);
        if (partes.length < 7) {
            throw new IOException("Línea CSV con formato inválido: " + linea);
        }

        try {
            String tipo = partes[0].trim();
            int id = Integer.parseInt(partes[1].trim());
            String titulo = partes[2].trim();
            int duracion = Integer.parseInt(partes[3].trim());
            String genero = partes[4].trim();
            String extra = partes[5].trim();
            String relaciones = partes[6].trim();

            switch (tipo) {
                case "Pelicula":
                    return parsearPelicula(id, titulo, duracion, genero, extra, relaciones);
                case "SerieDeTV":
                    return parsearSerie(id, titulo, duracion, genero, relaciones);
                case "Documental":
                    return parsearDocumental(id, titulo, duracion, genero, extra, relaciones);
                default:
                    throw new IOException("Tipo desconocido en CSV: " + tipo);
            }
        } catch (IllegalArgumentException e) {
            throw new IOException("Error al interpretar datos del CSV: " + e.getMessage(), e);
        }
    }

    private Pelicula parsearPelicula(int id, String titulo, int duracion, String genero, String estudio, String relaciones) {
        Pelicula pelicula = new Pelicula(id, titulo, duracion, genero, estudio);
        if (!relaciones.equals(SIN_RELACIONES) && !relaciones.isEmpty()) {
            for (String item : relaciones.split(SEPARADOR_ITEM_REGEX)) {
                String[] datos = item.split(SEPARADOR_CAMPO);
                if (datos.length == 3) {
                    pelicula.agregarActor(new Actor(datos[0], datos[1], Integer.parseInt(datos[2])));
                }
            }
        }
        return pelicula;
    }

    private SerieDeTV parsearSerie(int id, String titulo, int duracion, String genero, String relaciones) {
        SerieDeTV serie = new SerieDeTV(id, titulo, duracion, genero);
        if (!relaciones.equals(SIN_RELACIONES) && !relaciones.isEmpty()) {
            for (String item : relaciones.split(SEPARADOR_ITEM_REGEX)) {
                String[] datos = item.split(SEPARADOR_CAMPO);
                if (datos.length == 2) {
                    serie.agregarTemporada(new Temporada(Integer.parseInt(datos[0]), Integer.parseInt(datos[1])));
                }
            }
        }
        return serie;
    }

    private Documental parsearDocumental(int id, String titulo, int duracion, String genero, String tema, String relaciones) {
        Documental documental = new Documental(id, titulo, duracion, genero, tema);
        if (!relaciones.equals(SIN_RELACIONES) && !relaciones.isEmpty()) {
            for (String item : relaciones.split(SEPARADOR_ITEM_REGEX)) {
                String[] datos = item.split(SEPARADOR_CAMPO);
                if (datos.length == 3) {
                    documental.agregarInvestigador(new Investigador(datos[0], datos[1], datos[2]));
                }
            }
        }
        return documental;
    }

    private String limpiarTexto(String texto) {
        return texto.replace(",", " ").replace(":", " ").replace("|", " ").trim();
    }
}
