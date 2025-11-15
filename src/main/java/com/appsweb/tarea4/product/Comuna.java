package com.appsweb.tarea4.product;
import jakarta.persistence.*;;

@Entity
@Table(name = "comuna")
public class Comuna {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nombre;

    @Column(name = "region_id")
    private Integer regionId;

    // Constructors

    public Comuna() {
    }

    public Comuna(String nombre, Integer regionId) {
        this.nombre = nombre;
        this.regionId = regionId;
    }

    // Getters

    public Integer getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }
}
