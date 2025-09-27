package com.joaco_orbit.registro_login.controladores;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ControladorUsuario {

    @GetMapping("/")
    public String loginRegistro (@ModelAttribute("usuarioLogin"), @ModelAttribute("nuevoUsuario")){
        return "index";
    }

    @GetMapping("/inicio")
    public String inicio (){
        return "inicio";
    }

    @PostMapping("/procesa/registro")
    public String procesaRegistro(){
        return "redirect:/inicio";
    }

    @PostMapping("/procesa/login")
    public String procesaLogin(){
        return "redirect:/inicio";
    }
}