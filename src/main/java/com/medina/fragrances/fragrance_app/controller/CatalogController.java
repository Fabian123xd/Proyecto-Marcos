package com.medina.fragrances.fragrance_app.controller;

import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import com.medina.fragrances.fragrance_app.model.Fragrance;

@Controller
public class CatalogController {

    @GetMapping("/catalogo-dinamico")
    public String catalogo(Model model) {
        List<Fragrance> fragancias = List.of(
            new Fragrance(1, "AFNAN 9 PM EAU DE PARFUM", "AFNAN", 224.00, "/img/9pm.webp", "Fragancia oriental amaderada para hombre", "Para Él", "ON SALE 20%"),
            new Fragrance(2, "AFNAN 9 PM REBEL EAU DE PARFUM", "AFNAN", 278.40, "/img/9pm Rebel.webp", "Nafais Sharq Eau de Parfum unisex", "Unisex", "ON SALE 13%"),
            new Fragrance(3, "Amber Oud Aqua Dubai", "Amber", 464.00, "/img/Amber Oud Aqua Dubai.webp", "Club Couture Parfum", "Unisex", "ON SALE 20%"),
            new Fragrance(4, "Valentino Uomo Intense", "Valentino", 450.00, "/img/Valentino Uomo.webp", "Fragancia elegante y sofisticada", "Para Él", "MEJOR VENDIDO")
        );
        model.addAttribute("fragancias", fragancias);
        return "catalogo/catalogo-view";
    }
}
