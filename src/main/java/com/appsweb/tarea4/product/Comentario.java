package com.appsweb.tarea4.product;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "comentario")
public class Comentario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "fecha")
    private LocalDateTime fecha;

    @Column(name = "comentario")
    private String comentario;

    @Column(name = "id_foto")
    private Integer fotoId;


    // Constructors

    public Comentario() {
    }

    public Comentario(String nombre, LocalDateTime fecha, String comentario, Integer fotoId) {
        this.nombre = nombre;
        this.fecha = fecha;
        this.comentario = comentario;
        this.fotoId = fotoId;
    }
    // Getters

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public String getComentario() {
        return comentario;
    }

    public Integer getFotoId() {
        return fotoId;
    }

    // Setters

    public void setId(Long id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    public void setFotoId(Integer fotoId) {
        this.fotoId = fotoId;
    }

}
