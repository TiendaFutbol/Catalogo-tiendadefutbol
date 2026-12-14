package cl.tienda.ms.catalogo.config;

import java.nio.file.Path;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class ImagenConfig implements WebMvcConfigurer {
    @Value("${app.upload.dir:uploads/productos}")
    private String directorio;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String ruta = Path.of(directorio).toAbsolutePath().normalize().toUri().toString();
        registry.addResourceHandler("/uploads/productos/**")
                .addResourceLocations(ruta);
    }
}
