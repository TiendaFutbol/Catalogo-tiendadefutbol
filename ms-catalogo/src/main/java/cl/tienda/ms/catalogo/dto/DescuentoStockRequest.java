package cl.tienda.ms.catalogo.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

// Lo envia ms-ventas al pagar una orden: cuantas unidades descontar de cada producto.
public record DescuentoStockRequest(
        @NotNull @Positive Long productoId,
        @NotNull @Positive Integer cantidad
) {}
