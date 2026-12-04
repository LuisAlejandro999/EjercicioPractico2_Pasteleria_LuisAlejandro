package com.tuapellido.pasteleria.domain;
import jakarta.persistence.*; import java.math.BigDecimal;
@Entity @Table(name="detalle_pedido")
public class DetallePedido {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @Column(name="id_detalle") private Integer idDetalle;
 @ManyToOne @JoinColumn(name="id_pedido",nullable=false) private Pedido pedido;
 @ManyToOne @JoinColumn(name="id_postre",nullable=false) private Postre postre;
 @Column(name="precio_historico") private BigDecimal precioHistorico; private int cantidad;
 public Integer getIdDetalle(){return idDetalle;} public Pedido getPedido(){return pedido;} public void setPedido(Pedido v){pedido=v;}
 public Postre getPostre(){return postre;} public void setPostre(Postre v){postre=v;}
 public BigDecimal getPrecioHistorico(){return precioHistorico;} public void setPrecioHistorico(BigDecimal v){precioHistorico=v;}
 public int getCantidad(){return cantidad;} public void setCantidad(int v){cantidad=v;}
}
