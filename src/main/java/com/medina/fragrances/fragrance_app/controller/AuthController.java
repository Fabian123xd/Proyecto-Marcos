package com.medina.fragrances.fragrance_app.controller;

import com.medina.fragrances.fragrance_app.model.Usuario;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/auth")
public class AuthController {

    @PostMapping("/registrar")
    public String registrarUsuario(@ModelAttribute("usuario") Usuario usuario) {
        System.out.println("Datos recibidos en Java: " + usuario.getNombre());
        return "redirect:/login";
    }

    
    @PostMapping("/ingresar")
    public String ingresarUsuario(@ModelAttribute("usuario") Usuario usuario) {
        System.out.println("Intento de login con: " + usuario.getEmail());
        return "redirect:/";
    }
}