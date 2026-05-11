package com.medina.fragrances.fragrance_app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class HomeController {

    @GetMapping({"/", "/index.html"})
    public String home() {
        return "home/index";
    }

    @GetMapping({"/catalogo", "/catalogo.html"})
    public String catalogo() {
        return "catalogo";
    }

    @GetMapping({"/marcas", "/marcas.html"})
    public String marcas() {
        return "marcas";
    }

    @GetMapping({"/decants", "/decants.html"})
    public String decants() {
        return "decants";
    }

    @GetMapping({"/contacto", "/contacto.html"})
    public String contacto() {
        return "contacto";
    }

    @GetMapping({"/carrito", "/carrito.html"})
    public String carrito() {
        return "carrito";
    }

    @GetMapping({"/privacidad", "/privacidad.html"})
    public String privacidad() {
        return "privacidad";
    }

    @GetMapping({"/terminos", "/terminos.html"})
    public String terminos() {
        return "terminos";
    }

    @GetMapping("/{page}.html")
    public String htmlPage(@PathVariable String page) {
        if ("index".equals(page)) {
            return "home/index";
        }
        return page;
    }
}
