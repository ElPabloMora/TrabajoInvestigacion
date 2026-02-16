package com.investigacion.trabajoInvestigacion;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Holacontroller {
    @GetMapping("/")
    public String hola() {
        return "Hola Mundo";
    }
}
