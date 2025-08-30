package tareas.fullstack.publicaciones.model;

import java.time.LocalDate;
// Clase que representa una Publicación (post, artículo, etc.)
public class Publicacion {

    private Long id;
    private String titulo;
    private String creador;   
    private String contenido;
    private LocalDate fecha; // fecha de creación/publicación
// Constructor vacío
    public Publicacion() {}
// Constructor con todos los atributos
    public Publicacion(Long id, String titulo, String creador, String contenido, LocalDate fecha) {
        this.id = id;
        this.titulo = titulo;
        this.creador = creador;
        this.contenido = contenido;
        this.fecha = fecha;
    }
// Métodos getter y setter para acceder/modificar los atributos
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getCreador() {
        return creador;
    }
    public void setCreador(String creador) {
        this.creador = creador;
    }

    public String getContenido() {
        return contenido;
    }
    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    public LocalDate getFecha() {
        return fecha;
    }
    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }
}
