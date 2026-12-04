package com.tuapellido.pasteleria.controller;
import com.tuapellido.pasteleria.repository.CategoriaRepository; import com.tuapellido.pasteleria.domain.CategoriaPostre;
import org.springframework.stereotype.Controller;import org.springframework.ui.Model;import org.springframework.web.bind.annotation.*;
@Controller @RequestMapping("/categorias") public class CategoriaController{
 private final CategoriaRepository repo;public CategoriaController(CategoriaRepository r){repo=r;}
 @GetMapping public String listar(Model m){m.addAttribute("categorias",repo.findAll());return "categorias/lista";}
 @GetMapping("/nueva") public String nueva(Model m){m.addAttribute("categoria",new CategoriaPostre());return "categorias/form";}
 @PostMapping("/guardar") public String guardar(@ModelAttribute CategoriaPostre c){repo.save(c);return "redirect:/categorias";}
 @PostMapping("/eliminar/{id}") public String eliminar(@PathVariable Integer id){repo.deleteById(id);return "redirect:/categorias";}
}
