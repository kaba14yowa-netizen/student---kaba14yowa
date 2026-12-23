package com.example.springlesson;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MyShopController {

    @GetMapping("/myshop")
    public String products(Model model) {
        List<Product> products = new ArrayList<>();
        products.add(new Product(1, "ビール", 260, 10));
        products.add(new Product(2, "ワイン", 3500, 3));
        products.add(new Product(3, "日本酒", 2600, 5));
        products.add(new Product(4, "ウィスキー", 1500, 0));
        products.add(new Product(5, "リキュール", 200, 20));

        model.addAttribute("products", products);
        model.addAttribute("count", products.size());
        return "MyShop";
    }
}