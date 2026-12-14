package cl.tienda.ms.catalogo.service;

import cl.tienda.ms.catalogo.dto.ImagenResponse;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@Service
public class ImagenProductoService {
    private final Path carpeta;

    public ImagenProductoService(@Value("${app.upload.dir:uploads/productos}") String directorio) {
        this.carpeta = Path.of(directorio).toAbsolutePath().normalize();
    }

    public ImagenResponse guardar(MultipartFile archivo) {
        if (archivo == null || archivo.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Debes seleccionar una imagen");
        }

        if (archivo.getSize() > 5 * 1024 * 1024) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La imagen no puede superar los 5 MB");
        }

        String tipo = archivo.getContentType();
        String extension;

        if ("image/jpeg".equals(tipo)) {
            extension = ".jpg";
        } else if ("image/png".equals(tipo)) {
            extension = ".png";
        } else if ("image/webp".equals(tipo)) {
            extension = ".webp";
        } else {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Formato no permitido. Usa JPG, PNG o WEBP");
        }

        String nombre = UUID.randomUUID() + extension;

        try {
            Files.createDirectories(carpeta);
            Path destino = carpeta.resolve(nombre).normalize();

            if (!destino.startsWith(carpeta)) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Nombre de archivo no válido");
            }

            archivo.transferTo(destino);

            String url = ServletUriComponentsBuilder.fromCurrentContextPath()
                    .path("/uploads/productos/")
                    .path(nombre)
                    .toUriString();

            return new ImagenResponse(url);
        } catch (IOException e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "No se pudo guardar la imagen");
        }
    }
}
