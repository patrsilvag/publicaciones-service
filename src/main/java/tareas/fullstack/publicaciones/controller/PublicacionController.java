package tareas.fullstack.publicaciones.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tareas.fullstack.publicaciones.model.Publicacion;
import tareas.fullstack.publicaciones.model.Comentario;
import tareas.fullstack.publicaciones.model.Calificacion;
import tareas.fullstack.publicaciones.service.PublicacionService;

import jakarta.servlet.http.HttpServletRequest;
import java.util.*;

@RestController
@RequestMapping("/api/publicaciones") // Ruta base para todos los endpoints
public class PublicacionController {

    private final PublicacionService service;
 // Inyección del servicio a través del constructor
    public PublicacionController(PublicacionService service) {
        this.service = service;
    }
// Método auxiliar para validar que no se envíen query params no permitidos
    private ResponseEntity<Map<String,Object>> validarQueryParams(HttpServletRequest request, Set<String> permitidos) {
        Set<String> enviados = request.getParameterMap().keySet();
        for (String p : enviados) {
            if (!permitidos.contains(p)) {
                return ResponseEntity.badRequest().body(Map.of(
                        "error", "Parámetro no permitido",
                        "detalle", "El parámetro '" + p + "' no es válido para este endpoint"
                ));
            }
        }
        return null;
    }

// Lista todas las publicaciones, filtrando opcionalmente por autor y título
    @GetMapping
    public ResponseEntity<Map<String,Object>> listar(
            @RequestParam(required = false) String autor,
            @RequestParam(name = "titulo", required = false) String tituloContiene,
            HttpServletRequest request
    ) {
        ResponseEntity<Map<String,Object>> err = validarQueryParams(request, Set.of("autor", "titulo"));
        if (err != null) return err;

        if (autor != null && autor.isBlank()) autor = null;
        if (tituloContiene != null && tituloContiene.isBlank()) tituloContiene = null;

        List<Publicacion> data = service.listar(autor, tituloContiene);
        return ResponseEntity.ok(Map.of(
                "count", data.size(),
                "data", data
        ));
    }

  // Devuelve una publicación específica con su promedio de calificaciones
    @GetMapping("/{id}")
    public ResponseEntity<Map<String,Object>> obtener(@PathVariable Long id, HttpServletRequest request) {
        ResponseEntity<Map<String,Object>> err = validarQueryParams(request, Set.of());
        if (err != null) return err;

        if (id == null || id <= 0) {
            return ResponseEntity.badRequest().body(Map.of(
                    "error", "Parámetro inválido",
                    "detalle", "id debe ser positivo"
            ));
        }
        return service.buscarPorId(id)
                .map(p -> {
                    double promedio = service.promedio(id).orElse(0.0);
                    Map<String,Object> payload = new LinkedHashMap<>();
                    payload.put("publicacion", p);
                    payload.put("promedio", Math.round(promedio * 100.0) / 100.0);
                    return ResponseEntity.ok(payload);
                })
                .orElseGet(() -> ResponseEntity.status(404).body(Map.of(
                        "error", "No encontrado",
                        "detalle", "No existe la publicación con id=" + id
                )));
    }

  // Devuelve los comentarios de una publicación específica
    @GetMapping("/{id}/comentarios")
    public ResponseEntity<Map<String,Object>> comentarios(@PathVariable Long id, HttpServletRequest request) {
        ResponseEntity<Map<String,Object>> err = validarQueryParams(request, Set.of());
        if (err != null) return err;

        if (id == null || id <= 0) {
            return ResponseEntity.badRequest().body(Map.of(
                    "error", "Parámetro inválido",
                    "detalle", "id debe ser positivo"
            ));
        }
        if (service.buscarPorId(id).isEmpty()) {
            return ResponseEntity.status(404).body(Map.of(
                    "error", "No encontrado",
                    "detalle", "No existe la publicación con id=" + id
            ));
        }
        List<Comentario> data = service.comentarios(id);
        return ResponseEntity.ok(Map.of("count", data.size(), "data", data));
    }
// Devuelve las calificaciones de una publicación específica
    @GetMapping("/{id}/calificaciones")
    public ResponseEntity<Map<String,Object>> calificaciones(@PathVariable Long id, HttpServletRequest request) {
        ResponseEntity<Map<String,Object>> err = validarQueryParams(request, Set.of());
        if (err != null) return err;

        if (id == null || id <= 0) {
            return ResponseEntity.badRequest().body(Map.of(
                    "error", "Parámetro inválido",
                    "detalle", "id debe ser positivo"
            ));
        }
        if (service.buscarPorId(id).isEmpty()) {
            return ResponseEntity.status(404).body(Map.of(
                    "error", "No encontrado",
                    "detalle", "No existe la publicación con id=" + id
            ));
        }
        List<Calificacion> data = service.calificaciones(id);
        return ResponseEntity.ok(Map.of("count", data.size(), "data", data));
    }
}
