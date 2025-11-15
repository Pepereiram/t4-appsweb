package com.appsweb.tarea4.services;

import java.io.IOException;
import java.io.File;
import java.util.List;
import java.util.UUID;
import java.awt.*;
import java.awt.image.BufferedImage;

import javax.imageio.ImageIO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.appsweb.tarea4.product.repository.ComentarioRepository;
import com.appsweb.tarea4.product.repository.FotoRepository;
import com.appsweb.tarea4.product.Foto;

@Service
public class FotoService {
    @Autowired
    private FotoRepository fotoRepository;
    @Autowired
    private ComentarioRepository comentarioRepository;

    // Ruta base para guardar las imágenes
    private static final String BASE_DIR = "./src/main/resources/static/uploads/";

    public List<Foto> getAllFotos() {
        return fotoRepository.findAll();
    }

    public Foto getFotoById(int id) {
        return fotoRepository.findById(id).orElse(null);
    }

    public void saveFoto(MultipartFile file) throws IOException {
        String uuidFileName = UUID.randomUUID().toString();

        BufferedImage originalImage = ImageIO.read(file.getInputStream());

        // Crear y guardar la imagen de 120x120
        BufferedImage smallImage = resizeImage(originalImage, 120, 120);
        saveImage(smallImage, uuidFileName, "small/");

        // Crear y guardar la imagen de 640x480
        BufferedImage largeImage = resizeImage(originalImage, 640, 480);
        saveImage(largeImage, uuidFileName, "medium/");
        // Crear y guardar la imagen de 1000x1000
        BufferedImage bigImage = resizeImage(originalImage, 1000, 1000);
        saveImage(bigImage, uuidFileName, "big/");

        // Guardar la información de la foto original en la base de datos
        Foto foto = new Foto(BASE_DIR, uuidFileName, 5L);
        fotoRepository.save(foto);
    }

    private BufferedImage resizeImage(BufferedImage originalImage, int width, int height) {
        BufferedImage resizedImage = new BufferedImage(width, height, originalImage.getType());
        Graphics2D g = resizedImage.createGraphics();
        g.drawImage(originalImage, 0, 0, width, height, null);
        g.dispose();
        return resizedImage;
    }

    private void saveImage(BufferedImage image, String originalFileName, String prefix) throws IOException {
        String fileNameWithExtension = originalFileName + ".jpg";
        File outputFile = new File(BASE_DIR + prefix + fileNameWithExtension);
        ImageIO.write(image, "jpg", outputFile);
    }

    public void deleteFoto(int id) {
        fotoRepository.deleteById(id);
    }

    public long countComentariosByFotoId(Long fotoId) {
        return comentarioRepository.countByFotoId(fotoId.intValue());
    }

    public Foto getFotoByNombreArchivo(String nombreArchivo) {
        return fotoRepository.findByNombreArchivo(nombreArchivo);
    }
}