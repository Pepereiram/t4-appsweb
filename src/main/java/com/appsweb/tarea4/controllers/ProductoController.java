package com.appsweb.tarea4.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.ui.Model;
import com.appsweb.tarea4.product.Producto;
import com.appsweb.tarea4.product.repository.ProductoRepository;
import com.appsweb.tarea4.services.ProductoService;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import java.util.List;


public class ProductoController {
    @Autowired
    private ProductoRepository productoRepository;

    @GetMapping("/ver-productos")
    public String verProductos(Model model, @RequestParam(defaultValue = "0") int page) {
        Pageable pageable = PageRequest.of(page, 20);
        Page<Producto> productoPage = productoRepository.findAll(pageable);
        
        model.addAttribute("productos", productoPage.getContent());
        model.addAttribute("hasPrevious", productoPage.hasPrevious());
        model.addAttribute("hasNext", productoPage.hasNext());
        return "ver-productos";
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public String handleIllegalArgumentException(Model model, IllegalArgumentException ex) {
        model.addAttribute("errorMessage", ex.getMessage());
        return "error";
    }
}
