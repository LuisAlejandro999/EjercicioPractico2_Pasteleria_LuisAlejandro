package com.tuapellido.pasteleria.controller;
import com.tuapellido.pasteleria.service.CarritoService;import com.tuapellido.pasteleria.repository.PostreRepository;import jakarta.servlet.http.HttpSession;import org.springframework.stereotype.Controller;import org.springframework.ui.Model;import org.springframework.web.bind.annotation.*;import org.springframework.security.core.Authentication;
@Controller @RequestMapping("/carrito") public class CarritoController{
 private final CarritoService service;private final PostreRepository postres;public CarritoController(CarritoService s,PostreRepository p){service=s;postres=p;}
 @GetMapping public String ver(HttpSession s,Model m){m.addAttribute("items",service.items(s));m.addAttribute("postres",postres.findAll());return "carrito/index";}
 @PostMapping("/agregar") public String agregar(@RequestParam Integer id,@RequestParam(defaultValue="1") int cantidad,HttpSession s){service.agregar(s,id,cantidad);return "redirect:/carrito";}
 @PostMapping("/quitar/{id}") public String quitar(@PathVariable Integer id,HttpSession s){service.items(s).remove(id);return "redirect:/carrito";}
 @PostMapping("/confirmar") public String confirmar(HttpSession s,Authentication a){service.confirmar(s,a.getName());return "redirect:/pedidos/mis-pedidos";}
}
