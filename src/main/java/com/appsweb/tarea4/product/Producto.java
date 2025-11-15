package com.appsweb.tarea4.product;
import jakarta.persistence.*;

@Entity
@Table(name = "producto")
public class Producto {
    @Id
    @SequenceGenerator(
        name = "confession_sequence",
        sequenceName = "confession_sequence",
        allocationSize = 1
    )
    @GeneratedValue(
        strategy = GenerationType.SEQUENCE,
        generator = "confession_sequence"
    )
    private Integer id;

    @Enumerated(EnumType.STRING)
    private Tipo tipo;

    private String descripcion;
    
    @Column(name = "comuna_id")
    private Integer comunaId;
    
    @Column(name = "nombre_productor")
    private String nombreProductor;
    
    @Column(name = "email_productor")
    private String emailProductor;
    
    @Column(name = "celular_productor")
    private String celularProductor;

    // Constructors

    public Producto() {
    }

    public Producto(Tipo tipo, String descripcion, Integer comunaId, String nombreProductor, String emailProductor, String celularProductor) {
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.comunaId = comunaId;
        this.nombreProductor = nombreProductor;
        this.emailProductor = emailProductor;
        this.celularProductor = celularProductor;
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

    public String getNombreProductor() {
        return nombreProductor;
    }

    public String getEmailProductor() {
        return emailProductor;
    }

    public String getCelularProductor() {
        return celularProductor;
    }

    // Validador

    public boolean isValid() {
        return tipo != null && descripcion != null && comunaId != null && nombreProductor != null && emailProductor != null && celularProductor != null;
    }


}