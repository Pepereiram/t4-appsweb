package com.appsweb.tarea4.product.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.appsweb.tarea4.product.Foto;

public interface FotoRepository extends JpaRepository<Foto, Integer> {
    Foto findByNombreArchivo(String nombreArchivo);
}