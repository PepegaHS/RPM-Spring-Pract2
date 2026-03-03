package org.example.repairshop;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    @GetMapping("/")
    String home(){
        return "home";
    }

    @GetMapping("/calc") //redirect to calc.html
    String calc(){
        return "calc";
    }

    @GetMapping("/converter") // redirect to converter
    String converter(){
        return "converter";
    }

    @PostMapping("/home")
    String homePost(Model model,
    @RequestParam(value = "textPrint", required = true, defaultValue = "Пусто") String usertext)
    {
        model.addAttribute("text", usertext);
        return "home";
    }
}
