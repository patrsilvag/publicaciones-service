package tareas.fullstack.publicaciones.repository;

import org.springframework.stereotype.Repository;
import tareas.fullstack.publicaciones.model.Publicacion;
import tareas.fullstack.publicaciones.model.Comentario;
import tareas.fullstack.publicaciones.model.Calificacion;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class PublicacionRepository {
 // Listas en memoria que simulan tablas de una base de datos
    private final List<Publicacion> publicaciones = new ArrayList<>();
    private final List<Comentario> comentarios = new ArrayList<>();
    private final List<Calificacion> calificaciones = new ArrayList<>();
 // Constructor: inicializa datos de prueba en memoria
    public PublicacionRepository() {
        // Seed: 8+ publicaciones (id, titulo, creador, contenido, fecha)
        publicaciones.add(new Publicacion(1L, "Introducción a Spring Boot", "Ana", "Guía básica para iniciar con Spring Boot.", LocalDate.of(2025, 1, 5)));
        publicaciones.add(new Publicacion(2L, "Patrones de Diseño", "Luis", "Resumen de patrones más usados.", LocalDate.of(2025, 2, 3)));
        publicaciones.add(new Publicacion(3L, "Buenas prácticas REST", "Sofía", "Principios para construir APIs.", LocalDate.of(2025, 3, 10)));
        publicaciones.add(new Publicacion(4L, "Errores comunes en Java", "Marcos", "Lista de errores y cómo evitarlos.", LocalDate.of(2025, 4, 2)));
        publicaciones.add(new Publicacion(5L, "Guía de Maven", "Lucía", "Comandos y configuraciones clave.", LocalDate.of(2025, 4, 22)));
        publicaciones.add(new Publicacion(6L, "Introducción a Microservicios", "Pedro", "Conceptos esenciales.", LocalDate.of(2025, 5, 7)));
        publicaciones.add(new Publicacion(7L, "Testing sin frameworks", "Carla", "Estrategias de pruebas manuales.", LocalDate.of(2025, 6, 14)));
        publicaciones.add(new Publicacion(8L, "Seguridad básica", "Ana", "Cabeceras y prácticas simples.", LocalDate.of(2025, 7, 1)));
        publicaciones.add(new Publicacion(9L, "Logs efectivos", "Luis", "Cómo escribir logs útiles.", LocalDate.of(2025, 7, 20)));

        // Seed: 8+ comentarios (id, publicacionId, usuario, texto, fecha)
        comentarios.add(new Comentario(1L, 1L, "Mario", "Muy claro!", LocalDate.of(2025, 1, 6)));
        comentarios.add(new Comentario(2L, 1L, "Sofía", "Agregar ejemplos.", LocalDate.of(2025, 1, 7)));
        comentarios.add(new Comentario(3L, 2L, "Ana", "Buen resumen.", LocalDate.of(2025, 2, 4)));
        comentarios.add(new Comentario(4L, 3L, "Lucía", "Me ayudó mucho.", LocalDate.of(2025, 3, 12)));
        comentarios.add(new Comentario(5L, 4L, "Pedro", "Faltan casos edge.", LocalDate.of(2025, 4, 5)));
        comentarios.add(new Comentario(6L, 5L, "Marcos", "Excelente guía.", LocalDate.of(2025, 4, 23)));
        comentarios.add(new Comentario(7L, 6L, "Carla", "Bien explicado.", LocalDate.of(2025, 5, 9)));
        comentarios.add(new Comentario(8L, 7L, "Luis", "Útil para el examen.", LocalDate.of(2025, 6, 16)));
        comentarios.add(new Comentario(9L, 8L, "Ana", "Quiero más detalles.", LocalDate.of(2025, 7, 2)));

        // Seed: 8+ calificaciones (id, publicacionId, puntuacion, usuario, fecha)
        calificaciones.add(new Calificacion(1L, 1L, 5, "Mario", LocalDate.of(2025, 1, 6)));
        calificaciones.add(new Calificacion(2L, 1L, 4, "Sofía", LocalDate.of(2025, 1, 7)));
        calificaciones.add(new Calificacion(3L, 2L, 3, "Ana", LocalDate.of(2025, 2, 5)));
        calificaciones.add(new Calificacion(4L, 3L, 5, "Lucía", LocalDate.of(2025, 3, 12)));
        calificaciones.add(new Calificacion(5L, 3L, 4, "Pedro", LocalDate.of(2025, 3, 13)));
        calificaciones.add(new Calificacion(6L, 4L, 2, "Carla", LocalDate.of(2025, 4, 6)));
        calificaciones.add(new Calificacion(7L, 5L, 5, "Marcos", LocalDate.of(2025, 4, 24)));
        calificaciones.add(new Calificacion(8L, 6L, 4, "Luis", LocalDate.of(2025, 5, 10)));
        calificaciones.add(new Calificacion(9L, 7L, 3, "Ana", LocalDate.of(2025, 6, 17)));
        calificaciones.add(new Calificacion(10L, 8L, 4, "Pedro", LocalDate.of(2025, 7, 3)));
        calificaciones.add(new Calificacion(11L, 9L, 5, "Sofía", LocalDate.of(2025, 7, 22)));
    }
// Devuelve todas las publicaciones
    public List<Publicacion> findAllPublicaciones() {
        return publicaciones;
    }
 // Busca una publicación por id (devuelve Optional, puede estar vacío)
    public Optional<Publicacion> findPublicacionById(Long id) {
        return publicaciones.stream().filter(p -> p.getId().equals(id)).findFirst();
    }
 // Devuelve todos los comentarios asociados a una publicación
    public List<Comentario> findComentariosByPublicacionId(Long publicacionId) {
        return comentarios.stream()
                .filter(c -> c.getPublicacionId().equals(publicacionId))
                .collect(Collectors.toList());
    }
// Devuelve todas las calificaciones asociadas a una publicación
    public List<Calificacion> findCalificacionesByPublicacionId(Long publicacionId) {
        return calificaciones.stream()
                .filter(c -> c.getPublicacionId().equals(publicacionId))
                .collect(Collectors.toList());
    }
}
