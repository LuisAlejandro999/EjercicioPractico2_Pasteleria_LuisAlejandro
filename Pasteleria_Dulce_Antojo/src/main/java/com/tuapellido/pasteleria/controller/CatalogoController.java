package com.tuapellido.pasteleria.controller;
import com.tuapellido.pasteleria.repository.*; import com.tuapellido.pasteleria.domain.*; import org.springframework.stereotype.Controller; import org.springframework.ui.Model; import org.springframework.web.bind.annotation.*;
@Controller @RequestMapping("/postres")
public class CatalogoController {
 private final PostreRepository postres; private final CategoriaRepository categorias;
 public CatalogoController(PostreRepository p,CategoriaRepository c){postres=p;categorias=c;}
 @GetMapping("/catalogo") public String catalogo(Model m){m.addAttribute("postres",postres.findAll().stream().filter(Postre::isActivo).toList());return "postres/catalogo";}
 @GetMapping public String listar(Model m){m.addAttribute("postres",postres.findAll());return "postres/lista";}
 @GetMapping("/nuevo") public String nuevo(Model m){m.addAttribute("postre",new Postre());m.addAttribute("categorias",categorias.findAll());return "postres/form";}
 @PostMapping("/guardar") public String guardar(@ModelAttribute Postre p,@RequestParam Integer categoriaId){p.setCategoria(categorias.findById(categoriaId).orElseThrow());postres.save(p);return "redirect:/postres";}
 @PostMapping("/eliminar/{id}") public String eliminar(@PathVariable Integer id){postres.deleteById(id);return "redirect:/postres";}
}
