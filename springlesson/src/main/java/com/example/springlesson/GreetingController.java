package com.example.springlesson;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class GreetingController {

    @GetMapping("/greeting")
    public String greeting(@RequestParam(defaultValue = "ゲスト") String name, Model model) {
        model.addAttribute("userName", name);
        return "greeting";
    }

    @GetMapping("/members/{id}")
    public String member(@PathVariable int id, Model model) {
        model.addAttribute("memberId", id);
        return "member";

    }

    @GetMapping("/")
    public String top() {
        return "redirect:/greeting";
    }

    @GetMapping("/greeting-task")
    public String time(
            @RequestParam(defaultValue = "ゲスト") String name,
            @RequestParam(defaultValue = "8") int hour,
            Model model) {

        String greeting;

        if (hour >= 5 && hour <= 10) {
            greeting = "おはようございます";

        } else if (hour >= 11 && hour <= 17) {
            greeting = "こんにちは";

        } else {
            greeting = "こんばんは";
        }
        model.addAttribute("userName", name);
        model.addAttribute("greetingTask", greeting);
        return "greeting-task";

    }

}
