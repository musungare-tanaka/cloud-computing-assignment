package com.cloud.computing.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
public class ProductController {

    @GetMapping("/products")
    public List<Map<String, Object>> getProducts() {

        return List.of(
                Map.of(
                        "id", 1,
                        "name", "Handmade Wooden Bowl",
                        "price", 15.99,
                        "description", "Crafted from natural wood, eco-friendly"
                ),
                Map.of(
                        "id", 2,
                        "name", "Beaded Necklace",
                        "price", 9.50,
                        "description", "Colorful handmade beads necklace"
                ),
                Map.of(
                        "id", 3,
                        "name", "Woven Basket",
                        "price", 12.75,
                        "description", "Traditional handwoven basket"
                )
        );
    }
}