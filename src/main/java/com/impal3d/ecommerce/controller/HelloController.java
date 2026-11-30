package com.impal3d.ecommerce.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/hello")

    public String imprimirHello(){
        return "Hola Mundo desde impal3d";
    }
}
