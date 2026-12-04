package com.tuapellido.pasteleria.controller;
import com.tuapellido.pasteleria.repository.ParametroRepository;import com.tuapellido.pasteleria.domain.Parametro;import org.springframework.stereotype.Controller;import org.springframework.ui.Model;import org.springframework.web.bind.annotation.*;
@Controller @RequestMapping("/parametros") public class ParametroController{
 private final ParametroRepository repo;public ParametroController(ParametroRepository r){repo=r;}
 @GetMapping public String listar(Model m){m.addAttribute("parametros",repo.findAll());return "parametros/lista";}
 @GetMapping("/nuevo") public String nuevo(Model m){m.addAttribute("parametro",new Parametro());return "parametros/form";}
 @PostMapping("/guardar") public String guardar(@ModelAttribute Parametro p){repo.save(p);return "redirect:/parametros";}
}
