# Sistema de Gestión de Contenidos Audiovisuales (Código Limpio, SOLID y MVC)

Proyecto refactorizado en Java para la asignatura de **Programación Orientada a Objetos** (Unidad 4) de la **Universidad Politécnica Salesiana**. El sistema gestiona Películas, Series de TV y Documentales junto con sus relaciones (Actores, Temporadas e Investigadores), incorporando persistencia en archivos CSV, principios SOLID, arquitectura MVC y pruebas unitarias con JUnit 4.

---

## Mejoras Implementadas

### 1. Manejo de Archivos (Persistencia CSV)
* Implementación de lectura y escritura eficiente mediante `BufferedReader` y `BufferedWriter` con codificación `UTF-8` y bloques `try-with-resources`.
* Serialización en texto plano (`datos/contenidos.csv`) conservando tanto los atributos base como las colecciones internas (`Actor`, `Temporada`, `Investigador`).

### 2. Refactorización y Código Limpio
* **Eliminación de acoplamiento con consola en el Modelo:** Se reemplazaron los métodos `mostrarDetalles()` con `System.out.println` por representaciones `toString()` limpias.
* **Validaciones defensivas:** Verificación de datos nulos, cadenas vacías y valores fuera de rango en constructores y *setters*, lanzando `IllegalArgumentException`.
* **Eliminación de redundancia:** En `SerieDeTV` se eliminó el atributo duplicado de conteo de temporadas, calculándolo dinámicamente desde `temporadas.size()`.
* **Métodos cortos y cohesivos:** División de la lógica de conversión y lectura CSV en métodos privados específicos (`convertirACsv`, `parsearLinea`, `parsearPelicula`, etc.).

### 3. Aplicación de Principios SOLID
* **SRP (Single Responsibility Principle):** Cada clase tiene una única responsabilidad (el modelo encapsula datos, `ArchivoCsvRepositorio` gestiona archivos, `ConsolaVista` maneja la entrada/salida y `ContenidoController` coordina el flujo).
* **OCP (Open/Closed Principle):** `ContenidoAudiovisual` define el contrato polimórfico `obtenerTipo()`, permitiendo agregar nuevos tipos de contenido sin modificar la vista ni el controlador.
* **LSP (Liskov Substitution Principle):** `Pelicula`, `SerieDeTV` y `Documental` sustituyen de forma transparente a `ContenidoAudiovisual` en listas y operaciones generales.
* **ISP (Interface Segregation Principle):** División de la persistencia en interfaces pequeñas y específicas (`LectorContenido` y `EscritorContenido`), unificadas en `RepositorioContenido`.
* **DIP (Dependency Inversion Principle):** `ContenidoController` depende de la abstracción `RepositorioContenido` inyectada por constructor, desacoplando la lógica de negocio del almacenamiento físico.

### 4. Patrón de Diseño MVC
* **Modelo (`ups.poo.modelo`):** Entidades de dominio y reglas de validación.
* **Vista (`ups.poo.vista`):** Interfaz por consola (`ConsolaVista`) con validación de entradas numéricas y de texto.
* **Controlador (`ups.poo.controlador`):** Coordinación entre vista, modelo y repositorio (`ContenidoController`).

---

## Estructura del Proyecto

```text
Ups.Poo.Unidad4/
├── src/
│   └── ups/poo/
│       ├── Main.java
│       ├── controlador/
│       │   └── ContenidoController.java
│       ├── modelo/
│       │   ├── Actor.java
│       │   ├── ContenidoAudiovisual.java
│       │   ├── Documental.java
│       │   ├── Investigador.java
│       │   ├── Pelicula.java
│       │   ├── SerieDeTV.java
│       │   └── Temporada.java
│       ├── persistencia/
│       │   ├── ArchivoCsvRepositorio.java
│       │   ├── EscritorContenido.java
│       │   ├── LectorContenido.java
│       │   └── RepositorioContenido.java
│       └── vista/
│           └── ConsolaVista.java
├── test/
│   └── ups/poo/
│       ├── controlador/
│       │   └── ContenidoControllerTest.java
│       ├── modelo/
│       │   ├── DocumentalTest.java
│       │   ├── PeliculaTest.java
│       │   └── SerieDeTVTest.java
│       └── persistencia/
│           └── ArchivoCsvRepositorioTest.java
├── build.xml
├── manifest.mf
└── README.md