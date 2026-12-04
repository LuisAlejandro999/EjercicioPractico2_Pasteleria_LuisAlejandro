package com.tuapellido.pasteleria.domain;
import jakarta.persistence.*;
import java.math.BigDecimal; import java.time.LocalDateTime; import java.util.*;
@Entity @Table(name="pedido")
public class Pedido {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @Column(name="id_pedido") private Integer idPedido;
 @ManyToOne @JoinColumn(name="id_usuario",nullable=false) private Usuario usuario;
 private LocalDateTime fecha; private BigDecimal subtotal,impuesto,envio,total;
 @Column(columnDefinition="ENUM('Activo','Pagado','Anulado')") private String estado="Activo";
 @OneToMany(mappedBy="pedido",cascade=CascadeType.ALL) private List<DetallePedido> detalles=new ArrayList<>();
 public Integer getIdPedido(){return idPedido;} public Usuario getUsuario(){return usuario;} public void setUsuario(Usuario v){usuario=v;}
 public LocalDateTime getFecha(){return fecha;} public void setFecha(LocalDateTime v){fecha=v;}
 public BigDecimal getSubtotal(){return subtotal;} public void setSubtotal(BigDecimal v){subtotal=v;}
 public BigDecimal getImpuesto(){return impuesto;} public void setImpuesto(BigDecimal v){impuesto=v;}
 public BigDecimal getEnvio(){return envio;} public void setEnvio(BigDecimal v){envio=v;}
 public BigDecimal getTotal(){return total;} public void setTotal(BigDecimal v){total=v;}
 public String getEstado(){return estado;} public void setEstado(String v){estado=v;}
 public List<DetallePedido> getDetalles(){return detalles;} public void setDetalles(List<DetallePedido> v){detalles=v;}
}
