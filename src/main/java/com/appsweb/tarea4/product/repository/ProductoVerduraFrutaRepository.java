package com.appsweb.tarea4.product.repository;
import com.appsweb.tarea4.product.ProductoVerduraFruta;
import com.appsweb.tarea4.product.ProductoVerduraFrutaId;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoVerduraFrutaRepository extends JpaRepository<ProductoVerduraFruta, ProductoVerduraFrutaId> {
}
