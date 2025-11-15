package com.appsweb.tarea4.product;
import jakarta.persistence.*;

@Entity
@IdClass(PedidoVerduraFrutaId.class)
@Table(name = "pedido_verdura_fruta")
public class PedidoVerduraFruta {
    @Id
    @Column(name = "tipo_verdura_fruta_id")
    private Integer tipoVerduraFrutaId;

    @Id
    @Column(name = "pedido_id")
    private Integer pedidoId;

    // Constructors

    public PedidoVerduraFruta() {
    }

    public PedidoVerduraFruta(Integer tipoVerduraFrutaId, Integer pedidoId) {
        this.tipoVerduraFrutaId = tipoVerduraFrutaId;
        this.pedidoId = pedidoId;
    }
    
    // Getters

    public Integer getTipoVerduraFrutaId() {
        return tipoVerduraFrutaId;
    }

    public Integer getPedidoId() {
        return pedidoId;
    }
}
