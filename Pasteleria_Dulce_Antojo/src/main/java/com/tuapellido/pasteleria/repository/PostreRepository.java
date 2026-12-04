package com.tuapellido.pasteleria.repository;
import org.springframework.data.jpa.repository.*; import org.springframework.stereotype.Repository; import java.util.*; import com.tuapellido.pasteleria.domain.Postre;
@Repository public interface PostreRepository extends JpaRepository<Postre,Integer> { 
List<Postre> findByActivoTrueAndCategoria_IdCategoriaOrderByNombre(Integer id);
List<Postre> findByExistenciasGreaterThanAndPrecioBetween(int existencias, java.math.BigDecimal min, java.math.BigDecimal max);
@Query(value="SELECT p.nombre AS nombre, SUM(d.cantidad) AS unidades, SUM(d.cantidad*d.precio_historico) AS monto FROM detalle_pedido d JOIN postre p ON p.id_postre=d.id_postre JOIN pedido pe ON pe.id_pedido=d.id_pedido WHERE pe.estado <> 'Anulado' GROUP BY p.id_postre,p.nombre ORDER BY monto DESC",nativeQuery=true)
List<Object[]> reporteVentas();
 }
