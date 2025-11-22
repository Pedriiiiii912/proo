package com.proAula4.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PrediccionesController {

    @GetMapping("/admin/predicciones")
    public String mostrarPredicciones() {
        return "predicciones";
    }
}
