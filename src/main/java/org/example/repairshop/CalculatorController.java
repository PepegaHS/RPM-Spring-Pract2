package org.example.repairshop;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CalculatorController
    {
        @PostMapping("/calculator")
        public String calcPost(Model model,
                               @RequestParam("num1") String num1,
                               @RequestParam("action") String action,
                               @RequestParam("num2") String num2)

        {
            try {
                double n1 = Double.parseDouble(num1);
                double n2 = Double.parseDouble(num2);
                double result = 0;
                switch (action) {
                    case "+":
                        result = n1 + n2;
                        break;
                    case "-":
                        result = n1 - n2;
                        break;
                    case "*":
                        result = n1 * n2;
                        break;
                    case "/":
                        if (n2 != 0) {
                            result = n1 / n2;
                            break;
                        }
                }
                model.addAttribute("result", result);
            }
            catch (NumberFormatException ex) {
                model.addAttribute("result", 0);
            }
            return "result";
        }

    }

