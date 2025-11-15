package com.appsweb.tarea4.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.time.LocalDateTime;
import java.util.Formatter;
import java.util.List;
import java.util.stream.Collectors;

import com.appsweb.tarea4.product.Producto;
import com.appsweb.tarea4.product.Tipo;
import com.appsweb.tarea4.product.repository.FotoRepository;
import com.appsweb.tarea4.product.repository.ProductoRepository;
import com.appsweb.tarea4.product.repository.ProductoVerduraFrutaRepository;
import com.appsweb.tarea4.product.Comuna;
import com.appsweb.tarea4.product.Foto;
import com.appsweb.tarea4.product.ProductoVerduraFruta;
import com.appsweb.tarea4.product.ProductoVerduraFrutaId;
import com.appsweb.tarea4.product.repository.ComunaRepository;
import com.appsweb.tarea4.product.repository.TipoVerduraFrutaRepository;

@Service
public class ProductoService {

    private final String pathStatic = "./src/main/resources/static/uploads";
    private final ProductoRepository productoRepository;
    private final FotoRepository fotoRepository;
    private final ProductoVerduraFrutaRepository productoVerduraFrutaRepository;
    private final ComunaRepository comunaRepository;
    private final TipoVerduraFrutaRepository tipoVerduraFrutaRepository;

    @Autowired
    public ProductoService(ProductoRepository productoRepository,
                            FotoRepository fotoRepository,
                            ProductoVerduraFrutaRepository productoVerduraFrutaRepository,
                            ComunaRepository comunaRepository,
                            TipoVerduraFrutaRepository tipoVerduraFrutaRepository) {
        this.productoRepository = productoRepository;
        this.fotoRepository = fotoRepository;
        this.productoVerduraFrutaRepository = productoVerduraFrutaRepository;
        this.comunaRepository = comunaRepository;
        this.tipoVerduraFrutaRepository = tipoVerduraFrutaRepository;
    }

    public void addProduct(
        String tipo,
        String descripcion,
        Integer comunaId,
        String nombreProductor,
        String emailProductor,
        String celularProductor,
        List<MultipartFile> fotos,
        List<Integer> productosIds) throws Exception {

        Tipo productoTipo = Tipo.valueOf(tipo.toUpperCase());

        Producto producto = new Producto(
                productoTipo,
                descripcion,
                comunaId,
                nombreProductor,
                emailProductor,
                celularProductor);

        productoRepository.save(producto);
        
        // Guardamos las fotos
        if (fotos != null && !fotos.isEmpty()) {
            for (MultipartFile foto : fotos) {
                saveFoto(foto, producto);
            }
        }

        // Guardamos los productos en ProductoVerduraFruta
        if (productosIds != null && !productosIds.isEmpty()) {
            for (Integer productoId : productosIds) {
                saveProductoVerduraFruta(productoId, producto.getId());
            }
        }
    }

    private void saveFoto(MultipartFile foto, Producto producto) throws Exception {
        String originalFilename = foto.getOriginalFilename();
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        md.update(originalFilename.getBytes("UTF-8"));
        byte[] hash = md.digest();

        StringBuilder sb = new StringBuilder();
        for (byte b : hash) {
            sb.append(String.format("%02x", b));
        }

        String filename = sb.toString();
        String extension = originalFilename.substring(originalFilename.lastIndexOf(".") + 1);
        String imgFilename = filename + "." + extension;
        String relativePathImg = "/uploads/" + imgFilename;
        String finalPath = pathStatic + imgFilename;

        Path path = Paths.get(finalPath);
        Files.copy(foto.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);

        // El contructor de Foto espera un String rutaArchivo, String nombreArchivo, Producto producto
        Foto fotoEntity = new Foto(relativePathImg, imgFilename, 1L);
        fotoRepository.save(fotoEntity);
    }

    private void saveProductoVerduraFruta(Integer productoId, Integer tipoVerduraFrutaId) {
        //Guardamos los productos en ProductoVerduraFruta
        // Creamos un nuevo objeto de ProductoVerduraFruta
        ProductoVerduraFruta productoVerduraFruta = new ProductoVerduraFruta(productoId, tipoVerduraFrutaId);
        // Guardamos el objeto en la base de datos
        productoVerduraFrutaRepository.save(productoVerduraFruta);
    }

    public Integer findComunaIdByNombre(String comunaNombre) {
        Comuna comuna = comunaRepository.findByNombre(comunaNombre);
        return comuna != null ? comuna.getId() : null;
    }

    public List<Integer> findProductoIdsByNombres(List<String> productosNombres) {
        return productosNombres.stream()
                .map(nombre -> tipoVerduraFrutaRepository.findIdByNombre(nombre))
                .filter(id -> id != null)
                .collect(Collectors.toList());
    }
}