package com.appsweb.tarea4.product.repository;
import com.appsweb.tarea4.product.Comuna;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ComunaRepository extends JpaRepository<Comuna, Integer> {
    Comuna findByNombre(String nombre);
}