package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class TemperatureController {

    @GetMapping("/temperature")
    public String convertTemperature(
            @RequestParam(name = "celsius", required = false)
            Double celsius, Model model) {

        if (celsius != null) {
            double fahrenheit = (celsius * 9/5) + 32;
            double kelvin = celsius + 273.15;

            model.addAttribute("celsius", celsius);
            model.addAttribute("fahrenheit", fahrenheit);
            model.addAttribute("kelvin", kelvin);
        }

        return "Temperature"; // un’unica view
    }
}

