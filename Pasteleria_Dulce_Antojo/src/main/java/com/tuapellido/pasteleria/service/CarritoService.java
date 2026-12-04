package com.tuapellido.pasteleria.service;
import com.tuapellido.pasteleria.domain.*; import com.tuapellido.pasteleria.repository.*;
import jakarta.servlet.http.HttpSession; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
import java.math.*; import java.time.*; import java.util.*;
@Service
public class CarritoService {
 private final PostreRepository postres; private final PedidoRepository pedidos; private final UsuarioRepository usuarios; private final ParametroRepository parametros;
 public CarritoService(PostreRepository p,PedidoRepository pe,UsuarioRepository u,ParametroRepository pa){postres=p;pedidos=pe;usuarios=u;parametros=pa;}
 @SuppressWarnings("unchecked") public Map<Integer,Integer> items(HttpSession s){var m=(Map<Integer,Integer>)s.getAttribute("carrito"); if(m==null){m=new LinkedHashMap<>();s.setAttribute("carrito",m);} return m;}
 public void agregar(HttpSession s,Integer id,int cantidad){Postre p=postres.findById(id).orElseThrow();if(!p.isActivo()||cantidad<1||cantidad>p.getExistencias())throw new IllegalArgumentException("Cantidad no disponible");var m=items(s);int n=m.getOrDefault(id,0)+cantidad;if(n>p.getExistencias())throw new IllegalArgumentException("No hay existencias suficientes");m.put(id,n);}
 @Transactional public Pedido confirmar(HttpSession s,String username){
  var m=items(s); if(m.isEmpty())throw new IllegalArgumentException("El carrito está vacío");
  BigDecimal subtotal=BigDecimal.ZERO; Pedido pedido=new Pedido(); pedido.setUsuario(usuarios.findByUsername(username).orElseThrow()); pedido.setFecha(LocalDateTime.now());
  List<DetallePedido> ds=new ArrayList<>();
  for(var it:m.entrySet()){Postre p=postres.findById(it.getKey()).orElseThrow();int q=it.getValue();if(p.getExistencias()<q)throw new IllegalArgumentException("Existencias insuficientes: "+p.getNombre());subtotal=subtotal.add(p.getPrecio().multiply(BigDecimal.valueOf(q)));p.setExistencias(p.getExistencias()-q);DetallePedido d=new DetallePedido();d.setPedido(pedido);d.setPostre(p);d.setCantidad(q);d.setPrecioHistorico(p.getPrecio());ds.add(d);}
  BigDecimal iva=new BigDecimal(parametros.findAll().stream().filter(x->x.getClave().equals("IVA_PORCENTAJE")).findFirst().orElseThrow().getValor()).divide(new BigDecimal("100"));
  BigDecimal envio=new BigDecimal(parametros.findAll().stream().filter(x->x.getClave().equals("COSTO_ENVIO")).findFirst().orElseThrow().getValor());
  pedido.setSubtotal(subtotal);pedido.setImpuesto(subtotal.multiply(iva));pedido.setEnvio(envio);pedido.setTotal(subtotal.add(pedido.getImpuesto()).add(envio));pedido.setDetalles(ds);
  Pedido guardado=pedidos.save(pedido);m.clear();return guardado;
 }
}
