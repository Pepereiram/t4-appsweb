package com.appsweb.tarea4.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.appsweb.tarea4.product.Comentario;
import com.appsweb.tarea4.product.repository.ComentarioRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ComentarioService {

    @Autowired
    private ComentarioRepository comentarioRepository;

    public Comentario guardarComentario(Comentario comentario) {
        return comentarioRepository.save(comentario);
    }

    public List<Comentario> getComentariosByFotoId(Long fotoId) {
        return comentarioRepository.findByFotoId(fotoId);
    }
}
