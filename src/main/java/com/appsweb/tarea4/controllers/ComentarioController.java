package com.appsweb.tarea4.controllers;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.appsweb.tarea4.product.Comentario;
import com.appsweb.tarea4.services.ComentarioService;

@Controller
public class ComentarioController {

    @Autowired
    private ComentarioService comentarioService;

    @GetMapping("/comentario/nuevo")
    public String mostrarFormularioComentario(Model model) {
        model.addAttribute("Comentario", new Comentario());
        return "comentarioTest";
    }

    @PostMapping("/comentario/guardar")
    public String guardarComentario(@RequestParam("nombre") String nombre,
                                    @RequestParam("comentario") String comentario,
                                    @RequestParam("fecha") String fecha,
                                    @RequestParam("idFoto") Integer idFoto) {
        Comentario comentarioNuevo = new Comentario(nombre, LocalDateTime.now(), comentario, idFoto);
        comentarioService.guardarComentario(comentarioNuevo);
        return "redirect:/comentario/nuevo";
    }
}
