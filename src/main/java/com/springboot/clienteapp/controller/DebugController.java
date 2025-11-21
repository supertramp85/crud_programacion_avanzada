package com.springboot.clienteapp.controller;

import com.springboot.clienteapp.util.LogConsole;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DebugController {


    @GetMapping("/debug/clear")
    public String clearConsole() {
        LogConsole.clear();
        return "redirect:/";
    }
}
