package com.appsweb.tarea4.product.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

import com.appsweb.tarea4.product.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Integer>, PagingAndSortingRepository<Producto, Integer> {
}