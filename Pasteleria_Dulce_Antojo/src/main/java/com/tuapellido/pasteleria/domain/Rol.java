package com.tuapellido.pasteleria.domain;
import jakarta.persistence.*;
@Entity @Table(name="rol")
public class Rol {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @Column(name="id_rol") private Integer idRol;
 @Column(unique=true,nullable=false) private String nombre;
 public Integer getIdRol(){return idRol;} public String getNombre(){return nombre;} public void setNombre(String n){nombre=n;}
}
