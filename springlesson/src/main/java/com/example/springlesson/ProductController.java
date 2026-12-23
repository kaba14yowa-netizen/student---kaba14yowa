package com.example.springlesson;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ProductController {

    @GetMapping("/products")
    public String products(Model model) {
        List<Product> products = new ArrayList<>();
        products.add(new Product(1, "ノート", 150, 20));
        products.add(new Product(2, "ボールペン", 100, 0));
        products.add(new Product(3, "消しゴム", 80, 15));
        products.add(new Product(4, "万年筆", 3500, 3));

        model.addAttribute("products", products);
        return "products";
    }
}