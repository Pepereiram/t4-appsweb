package com.appsweb.tarea4.services;
import org.hibernate.type.descriptor.java.LocalDateJavaType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cglib.core.Local;

import com.appsweb.tarea4.product.Comentario;
import com.appsweb.tarea4.product.repository.ComentarioRepository;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;
import java.time.LocalDateTime;

public class AppService {
    private final String pathStatic = "src/main/resources/static/";
    private final ComentarioRepository comentarioRepository;

    @Autowired
    public AppService(ComentarioRepository comentarioRepository) {
        this.comentarioRepository = comentarioRepository;
    }

    public List<Map<String, String>> getComentarios() {
        List<Comentario> comentarios = comentarioRepository.findAll();
        List<Map<String, String>> comentariosMap = new ArrayList<>();
        for (Comentario comentario : comentarios) {
            // Cada comentario tiene (nombre, fecha, comentario, fotoId)
            //Guardamos cada comentario en el mapa
            Map<String, String> comentarioMap = new HashMap<>();
            comentarioMap.put("nombre", comentario.getNombre());
            comentarioMap.put("fecha", comentario.getFecha().toString());
            comentarioMap.put("comentario", comentario.getComentario());
            comentarioMap.put("fotoId", comentario.getFotoId().toString());
            comentariosMap.add(comentarioMap);
        }
        return comentariosMap;
    }

    
    public void handlePostRequest(Map<String, String> body) {
        // Obtenemos los datos del comentario
        String nombre = body.get("nombre");
        String comentario = body.get("comentario");
        Integer fotoId = Integer.parseInt(body.get("fotoId"));
        LocalDateTime fecha = LocalDateTime.now();
        // Creamos el comentario
        Comentario newComentario = new Comentario(nombre, fecha, comentario, fotoId);
        // Guardamos el comentario
        comentarioRepository.save(newComentario);
    }

}
