package cl.tienda.ms.catalogo.repository;

import cl.tienda.ms.catalogo.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
    List<Producto> findByCategoria_IdOrderByIdAsc(Long categoriaId);
    List<Producto> findByEsPortadaTrueOrderByOrdenDestacadoAscIdAsc();
    List<Producto> findByStockLessThanEqualOrderByStockAscIdAsc(Integer stock);
    List<Producto> findDistinctByColecciones_IdOrderByIdAsc(Long coleccionId);
    boolean existsByColecciones_Id(Long coleccionId);

    // Descuenta solo si alcanza el stock. Devuelve 0 si no se pudo descontar.
    // Al hacerlo en una sola sentencia, dos compras al mismo tiempo no pueden vender la misma unidad.
    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query("update Producto p set p.stock = p.stock - :cantidad where p.id = :id and p.stock >= :cantidad")
    int descontarStock(@Param("id") Long id, @Param("cantidad") Integer cantidad);
}
