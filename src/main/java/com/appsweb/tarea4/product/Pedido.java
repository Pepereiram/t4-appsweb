package com.appsweb.tarea4.product;
import jakarta.persistence.*;

@Entity
@Table(name = "pedido")
public class Pedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Enumerated(EnumType.STRING)
    private Tipo tipo;

    private String descripcion;

    @Column(name = "comuna_id")
    private Integer comunaId;

    @Column(name = "nombre_comprador")
    private String nombreComprador;

    @Column(name = "email_comprador")
    private String emailComprador;

    @Column(name = "celular_comprador")
    private String celularComprador;

    // Constructors

    public Pedido() {
    }

    public Pedido(Tipo tipo, String descripcion, Integer comunaId, String nombreComprador, String emailComprador, String celularComprador) {
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.comunaId = comunaId;
        this.nombreComprador = nombreComprador;
        this.emailComprador = emailComprador;
        this.celularComprador = celularComprador;
    }
    
    // Getters

    public Integer getId() {
        return id;
    }

    public Tipo getTipo() {
        return tipo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public Integer getComunaId() {
        return comunaId;
    }

    public String getNombreComprador() {
        return nombreComprador;
    }

    public String getEmailComprador() {
        return emailComprador;
    }

    public String getCelularComprador() {
        return celularComprador;
    }

    
}