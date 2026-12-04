package com.tuapellido.pasteleria.controller;
import com.tuapellido.pasteleria.repository.PedidoRepository;import org.springframework.stereotype.Controller;import org.springframework.ui.Model;import org.springframework.web.bind.annotation.*;import org.springframework.security.core.Authentication;
@Controller @RequestMapping("/pedidos") public class PedidoController{
 private final PedidoRepository repo;public PedidoController(PedidoRepository r){repo=r;}
 @GetMapping("/mis-pedidos") public String misPedidos(Authentication a,Model m){m.addAttribute("pedidos",repo.findByUsuario_UsernameOrderByFechaDesc(a.getName()));return "pedidos/lista";}
}
