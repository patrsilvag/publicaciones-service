package tareas.fullstack.publicaciones.model;

import java.time.LocalDate;
// Clase que representa un Comentario hecho por un usuario en una publicación
public class Comentario {

    private Long id;
    private Long publicacionId;
    private String usuario;   // antes era 'autor'
    private String texto;
    private LocalDate fecha;
// Constructor vacío
    public Comentario() {}
// Constructor con todos los atributos
    public Comentario(Long id, Long publicacionId, String usuario, String texto, LocalDate fecha) {
        this.id = id;
        this.publicacionId = publicacionId;
        this.usuario = usuario;
        this.texto = texto;
        this.fecha = fecha;
    }
// Métodos getter y setter para acceder/modificar los atributos
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public Long getPublicacionId() {
        return publicacionId;
    }
    public void setPublicacionId(Long publicacionId) {
        this.publicacionId = publicacionId;
    }

    public String getUsuario() {
        return usuario;
    }
    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getTexto() {
        return texto;
    }
    public void setTexto(String texto) {
        this.texto = texto;
    }

    public LocalDate getFecha() {
        return fecha;
    }
    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }
}
