package com.appsweb.tarea4.product;

import java.io.Serializable;
import java.util.Objects;

public class ProductoVerduraFrutaId implements Serializable {
    private Integer productoId;
    private Integer tipoVerduraFrutaId;

    // Getters, Setters, hashCode and equals

    public ProductoVerduraFrutaId() {
    }

    public ProductoVerduraFrutaId(Integer productoId, Integer tipoVerduraFrutaId) {
        this.productoId = productoId;
        this.tipoVerduraFrutaId = tipoVerduraFrutaId;
    }

    public Integer getProductoId() {
        return productoId;
    }

    public void setProductoId(Integer productoId) {
        this.productoId = productoId;
    }

    public Integer getTipoVerduraFrutaId() {
        return tipoVerduraFrutaId;
    }

    public void setTipoVerduraFrutaId(Integer tipoVerduraFrutaId) {
        this.tipoVerduraFrutaId = tipoVerduraFrutaId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ProductoVerduraFrutaId)) return false;
        ProductoVerduraFrutaId that = (ProductoVerduraFrutaId) o;
        return Objects.equals(getProductoId(), that.getProductoId()) && Objects.equals(getTipoVerduraFrutaId(), that.getTipoVerduraFrutaId());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getProductoId(), getTipoVerduraFrutaId());
    }
}
