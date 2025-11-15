package com.appsweb.tarea4.product.repository;
import com.appsweb.tarea4.product.TipoVerduraFruta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TipoVerduraFrutaRepository extends JpaRepository<TipoVerduraFruta, Integer> {
    Integer findIdByNombre(String nombre);
}
