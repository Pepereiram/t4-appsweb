package com.appsweb.tarea4.product;

import jakarta.persistence.*;

@Entity
@Table(name = "foto")
public class Foto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ruta_archivo")
    private String rutaArchivo;

    @Column(name = "nombre_archivo")
    private String nombreArchivo;

    @Column(name = "producto_id", nullable = false)
    private Long productoId;

    // Constructors

    public Foto() {
    }

    public Foto(String rutaArchivo, String nombreArchivo, Long productoId) {
        this.rutaArchivo = rutaArchivo;
        this.nombreArchivo = nombreArchivo;
        this.productoId = productoId;
    }

    // Getters

    public Long getId() {
        return id;
    }

    public String getRutaArchivo() {
        return rutaArchivo;
    }

    public String getNombreArchivo() {
        return nombreArchivo;
    }

    public Long getProductoId() {
        return productoId;
    }

    // Setters
    
    public void setId(Long id) {
        this.id = id;
    }

    public void setRutaArchivo(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }

    public void setNombreArchivo(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    public void setProductoId(Long productoId) {
        this.productoId = productoId;
    }
}
