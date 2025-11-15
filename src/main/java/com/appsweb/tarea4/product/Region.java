package com.appsweb.tarea4.product;
import jakarta.persistence.*;;

@Entity
@Table(name = "region")
public class Region {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nombre;

    // Constructors

    public Region() {
    }

    public Region(String nombre) {
        this.nombre = nombre;
    }
    // Getters

    public Integer getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }
}
