package com.appsweb.tarea4.product;

import java.io.Serializable;
import java.util.Objects;

public class PedidoVerduraFrutaId implements Serializable {
    private Integer tipoVerduraFrutaId;
    private Integer pedidoId;

    // Constructors

    public PedidoVerduraFrutaId() {
    }

    public PedidoVerduraFrutaId(Integer tipoVerduraFrutaId, Integer pedidoId) {
        this.tipoVerduraFrutaId = tipoVerduraFrutaId;
        this.pedidoId = pedidoId;
    }
    // Getters, Setters, hashCode and equals

    public Integer getTipoVerduraFrutaId() {
        return tipoVerduraFrutaId;
    }

    public void setTipoVerduraFrutaId(Integer tipoVerduraFrutaId) {
        this.tipoVerduraFrutaId = tipoVerduraFrutaId;
    }

    public Integer getPedidoId() {
        return pedidoId;
    }

    public void setPedidoId(Integer pedidoId) {
        this.pedidoId = pedidoId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PedidoVerduraFrutaId)) return false;
        PedidoVerduraFrutaId that = (PedidoVerduraFrutaId) o;
        return Objects.equals(getTipoVerduraFrutaId(), that.getTipoVerduraFrutaId()) && Objects.equals(getPedidoId(), that.getPedidoId());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getTipoVerduraFrutaId(), getPedidoId());
    }

}