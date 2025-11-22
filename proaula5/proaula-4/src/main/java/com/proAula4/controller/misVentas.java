package com.proAula4.controller;

import com.proAula4.services.VentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class misVentas {

    @Autowired
    private VentaService ventaService;


    @GetMapping("/usuario/mis-ventas")
    public String misVentas(Model model, Authentication auth) {

        // Obtener el usuario autenticado
        String usuario = auth.getName();

        model.addAttribute("titulo", "Mis Ventas");
        model.addAttribute("ventas", ventaService.listarPorUsuario(usuario));

        return "usuario/mis-ventas";
    }
}
