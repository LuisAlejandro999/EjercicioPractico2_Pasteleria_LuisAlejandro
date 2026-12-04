package com.tuapellido.pasteleria.controller;
import com.tuapellido.pasteleria.repository.*;import org.springframework.stereotype.Controller;import org.springframework.ui.Model;import org.springframework.web.bind.annotation.*;import java.math.BigDecimal;
@Controller @RequestMapping("/consultas") public class ConsultaController{
 private final PostreRepository repo;private final CategoriaRepository cats;public ConsultaController(PostreRepository r,CategoriaRepository c){repo=r;cats=c;}
 @GetMapping("/postres") public String consultas(Model m){m.addAttribute("categorias",cats.findAll());return "consultas/postres";}
 @PostMapping("/categoria") public String categoria(@RequestParam Integer categoriaId,Model m){m.addAttribute("categorias",cats.findAll());m.addAttribute("resultado",repo.findByActivoTrueAndCategoria_IdCategoriaOrderByNombre(categoriaId));m.addAttribute("tipo","Por categoría");return "consultas/postres";}
 @PostMapping("/precio") public String precio(@RequestParam BigDecimal minimo,@RequestParam BigDecimal maximo,Model m){m.addAttribute("categorias",cats.findAll());m.addAttribute("resultado",repo.findByExistenciasGreaterThanAndPrecioBetween(0,minimo,maximo));m.addAttribute("tipo","Por precio y existencias");return "consultas/postres";}
 @GetMapping("/reporte") public String reporte(Model m){m.addAttribute("reporte",repo.reporteVentas());return "consultas/reporte";}
}
