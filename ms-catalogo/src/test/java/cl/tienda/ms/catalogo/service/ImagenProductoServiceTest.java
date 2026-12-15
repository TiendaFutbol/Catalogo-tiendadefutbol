package cl.tienda.ms.catalogo.service;

import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.server.ResponseStatusException;

import static org.junit.jupiter.api.Assertions.*;

class ImagenProductoServiceTest {
    ImagenProductoService servicio = new ImagenProductoService("target/imagenes-test");

    @Test
    void guardaUnaImagenPng() {
        // La URL de la imagen se arma con la peticion actual
        RequestContextHolder.setRequestAttributes(new ServletRequestAttributes(new MockHttpServletRequest()));
        MockMultipartFile foto = new MockMultipartFile("archivo", "foto.png", "image/png", new byte[]{1, 2, 3});

        String url = servicio.guardar(foto).url();

        assertTrue(url.contains("/uploads/productos/"));
    }

    @Test
    void rechazaUnArchivoQueNoEsImagen() {
        MockMultipartFile archivo = new MockMultipartFile("archivo", "virus.exe", "application/octet-stream", new byte[]{1});

        assertThrows(ResponseStatusException.class, () -> servicio.guardar(archivo));
    }
}
