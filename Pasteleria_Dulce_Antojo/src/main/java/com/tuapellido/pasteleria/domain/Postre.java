package com.tuapellido.pasteleria.domain;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
@Entity @Table(name="postre")
public class Postre {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @Column(name="id_postre") private Integer idPostre;
 @ManyToOne @JoinColumn(name="id_categoria",nullable=false) private CategoriaPostre categoria;
 @NotBlank @Size(max=60) private String nombre;
 @Size(max=200) private String descripcion;
 @NotNull @DecimalMin("0.01") private BigDecimal precio;
 @Min(0) private int existencias;
 private boolean activo=true;
 public Integer getIdPostre(){return idPostre;} public void setIdPostre(Integer v){idPostre=v;}
 public CategoriaPostre getCategoria(){return categoria;} public void setCategoria(CategoriaPostre v){categoria=v;}
 public String getNombre(){return nombre;} public void setNombre(String v){nombre=v;}
 public String getDescripcion(){return descripcion;} public void setDescripcion(String v){descripcion=v;}
 public BigDecimal getPrecio(){return precio;} public void setPrecio(BigDecimal v){precio=v;}
 public int getExistencias(){return existencias;} public void setExistencias(int v){existencias=v;}
 public boolean isActivo(){return activo;} public void setActivo(boolean v){activo=v;}
}
