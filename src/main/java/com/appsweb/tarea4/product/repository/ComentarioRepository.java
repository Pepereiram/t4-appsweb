package com.appsweb.tarea4.product.repository;
import com.appsweb.tarea4.product.Comentario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ComentarioRepository extends JpaRepository<Comentario, Long> {
    long countByFotoId(int fotoId);
    List<Comentario> findByFotoId(Long fotoId);
}
