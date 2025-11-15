package com.appsweb.tarea4.product;
import jakarta.persistence.*;

@Entity
@Table(name = "tipo_verdura_fruta")
public class TipoVerduraFruta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nombre;

    // Constructors

    public TipoVerduraFruta() {
    }

    public TipoVerduraFruta(String nombre) {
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
