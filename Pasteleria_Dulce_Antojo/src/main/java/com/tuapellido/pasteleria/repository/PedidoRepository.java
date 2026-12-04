package com.tuapellido.pasteleria.repository;
import org.springframework.data.jpa.repository.*; import org.springframework.stereotype.Repository; import java.util.*; import com.tuapellido.pasteleria.domain.Pedido;
@Repository public interface PedidoRepository extends JpaRepository<Pedido,Integer> { List<Pedido> findByUsuario_UsernameOrderByFechaDesc(String username); }
