package tareas.fullstack.publicaciones.service;

import org.springframework.stereotype.Service;
import tareas.fullstack.publicaciones.model.Calificacion;
import tareas.fullstack.publicaciones.model.Comentario;
import tareas.fullstack.publicaciones.model.Publicacion;
import tareas.fullstack.publicaciones.repository.PublicacionRepository;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class PublicacionService {

    private final PublicacionRepository repo;
// Inyección del repositorio (con constructor)
    public PublicacionService(PublicacionRepository repo) {
        this.repo = repo;
    }
  // Lista todas las publicaciones, con filtros opcionales por autor o título
    public List<Publicacion> listar(String autor, String tituloContiene) {
        return repo.findAllPublicaciones().stream()
                .filter(p -> autor == null || p.getCreador().equalsIgnoreCase(autor))
                .filter(p -> tituloContiene == null || p.getTitulo().toLowerCase().contains(tituloContiene.toLowerCase()))
                .collect(Collectors.toList());
    }
// Busca una publicación por su id
    public Optional<Publicacion> buscarPorId(Long id) {
        return repo.findPublicacionById(id);
    }
 // Devuelve todos los comentarios asociados a una publicación
    public List<Comentario> comentarios(Long publicacionId) {
        return repo.findComentariosByPublicacionId(publicacionId);
    }
// Devuelve todas las calificaciones asociadas a una publicación
    public List<Calificacion> calificaciones(Long publicacionId) {
        return repo.findCalificacionesByPublicacionId(publicacionId);
    }
   // Calcula el promedio de las calificaciones de una publicación
    public Optional<Double> promedio(Long publicacionId) {
        List<Calificacion> list = repo.findCalificacionesByPublicacionId(publicacionId);
        if (list.isEmpty()) return Optional.empty();
        // Validación manual 1..5
        List<Integer> valores = list.stream()
                .map(Calificacion::getPuntuacion)
                .filter(v -> v != null && v >= 1 && v <= 5)
                .collect(Collectors.toList());
        if (valores.isEmpty()) return Optional.empty();
        double avg = valores.stream().mapToInt(Integer::intValue).average().orElse(0.0);
        return Optional.of(avg);
    }
}
