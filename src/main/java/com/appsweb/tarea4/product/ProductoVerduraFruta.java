package com.appsweb.tarea4.product;
import jakarta.persistence.*;

@Entity
@IdClass(ProductoVerduraFrutaId.class)
@Table(name = "producto_verdura_fruta")
public class ProductoVerduraFruta {
    @Id
    @Column(name = "producto_id")
    private Integer productoId;

    @Id
    @Column(name = "tipo_verdura_fruta_id")
    private Integer tipoVerduraFrutaId;

    // Constructors

    public ProductoVerduraFruta() {
    }

    public ProductoVerduraFruta(Integer productoId, Integer tipoVerduraFrutaId) {
        this.productoId = productoId;
        this.tipoVerduraFrutaId = tipoVerduraFrutaId;
    }
    // Getters

    public Integer getProductoId() {
        return productoId;
    }

    public Integer getTipoVerduraFrutaId() {
        return tipoVerduraFrutaId;
    }
}
