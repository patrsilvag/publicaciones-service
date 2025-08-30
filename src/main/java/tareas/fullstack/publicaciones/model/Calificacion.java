package tareas.fullstack.publicaciones.model;

import java.time.LocalDate;

public class Calificacion {

    private Long id;
    private Long publicacionId;
    private Integer puntuacion; // rango de puntuacion 1..5
    private String usuario;     // quien califica 
    private LocalDate fecha;
// Constructor vacío 
    public Calificacion() {}
 // Constructor con todos los atributos
    public Calificacion(Long id, Long publicacionId, Integer puntuacion, String usuario, LocalDate fecha) {
        this.id = id;
        this.publicacionId = publicacionId;
        this.puntuacion = puntuacion;
        this.usuario = usuario;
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

    public Integer getPuntuacion() {
        return puntuacion;
    }
    public void setPuntuacion(Integer puntuacion) {
        this.puntuacion = puntuacion;
    }

    public String getUsuario() {
        return usuario;
    }
    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public LocalDate getFecha() {
        return fecha;
    }
    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }
}
