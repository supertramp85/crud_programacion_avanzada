package com.springboot.clienteapp.controller;

import com.springboot.clienteapp.util.LogConsole;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping({"/","/home","/index"})
    public String index(Model model) {

        LogConsole.debug("Entró a la página HOME");

        model.addAttribute("logs", LogConsole.getLogs());
        return "home";
    }
}
