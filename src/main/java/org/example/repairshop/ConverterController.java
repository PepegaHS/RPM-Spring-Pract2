package org.example.repairshop;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ConverterController {
    @PostMapping("/converter")
    String controllerPost(
        Model model,
        @RequestParam(value = "amount", required = true, defaultValue = "Пусто") String amount,
        @RequestParam(value = "currency1") String currency1,
        @RequestParam(value = "currency2") String currency2){

        try{
            Double money = Double.parseDouble(amount);
            Double result = 0.00;

            switch (currency1) {

                case "₽":
                    switch (currency2) {
                        case "₽": result = money; break;
                        case "$": result = money * 0.013; break;
                        case "€": result = money * 0.011; break;
                    }
                    break;

                case "$":
                    switch (currency2) {
                        case "₽": result = money * 77.66; break;
                        case "$": result = money; break;
                        case "€": result = money * 0.86; break;
                    }
                    break;

                case "€":
                    switch (currency2) {
                        case "₽": result = money * 90.22; break;
                        case "$": result = money * 1.16; break;
                        case "€": result = money; break;
                    }
                    break;
            }
            model.addAttribute("result", result);
        }
        catch(Exception e){
            model.addAttribute("error", "Вводить следует только числа!");
        }
        return "converter";
    }
}
