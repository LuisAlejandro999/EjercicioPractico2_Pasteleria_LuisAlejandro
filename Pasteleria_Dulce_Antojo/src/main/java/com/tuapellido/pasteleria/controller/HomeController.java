package com.tuapellido.pasteleria.controller;
import org.springframework.stereotype.Controller; import org.springframework.web.bind.annotation.*;
@Controller public class HomeController {
 @GetMapping("/") public String inicio(){return "index";}
 @GetMapping("/login") public String login(){return "login";}
 @GetMapping("/acceso-denegado") public String denegado(){return "denegado";}
}
