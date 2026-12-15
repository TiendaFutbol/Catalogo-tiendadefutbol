package cl.tienda.ms.catalogo.service;

import cl.tienda.ms.catalogo.dto.DescuentoStockRequest;
import cl.tienda.ms.catalogo.dto.ProductoRequest;
import cl.tienda.ms.catalogo.dto.ProductoResponse;
import cl.tienda.ms.catalogo.repository.CategoriaRepository;
import cl.tienda.ms.catalogo.repository.ColeccionRepository;
import cl.tienda.ms.catalogo.repository.ProductoRepository;
import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ProductoServiceTest {
    ProductoRepository productos = mock(ProductoRepository.class);
    ProductoService servicio = new ProductoService(productos, mock(CategoriaRepository.class), mock(ColeccionRepository.class));

    @Test
    void creaUnProducto() {
        when(productos.save(any())).thenAnswer(i -> i.getArgument(0));
        ProductoRequest request = new ProductoRequest("Camiseta Chile", new BigDecimal("39990"),
                "/productos/chile-local.png", null, null, false, null, 50, null);

        ProductoResponse respuesta = servicio.crear(request);

        assertEquals("Camiseta Chile", respuesta.titulo());
        assertEquals(50, respuesta.stock());
    }

    @Test
    void buscarUnProductoQueNoExisteDaError() {
        when(productos.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResponseStatusException.class, () -> servicio.buscar(99L));
    }

    @Test
    void descuentaElStock() {
        when(productos.descontarStock(5L, 2)).thenReturn(1);

        servicio.descontarStock(List.of(new DescuentoStockRequest(5L, 2)));

        verify(productos).descontarStock(5L, 2);
    }

    @Test
    void sinStockSuficienteDaError() {
        when(productos.descontarStock(5L, 2)).thenReturn(0);

        assertThrows(ResponseStatusException.class,
                () -> servicio.descontarStock(List.of(new DescuentoStockRequest(5L, 2))));
    }
}
