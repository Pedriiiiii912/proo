package com.proAula4.controller;

import com.proAula4.model.Usuario;
import com.proAula4.services.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import com.proAula4.repository.UsuarioRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class UserController {

    @Autowired
    private UsuarioRepository usuarioRepository;


    private final DashboardService dashboardService;

    public UserController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/usuario")
    public String dashboard(Model model) {

        model.addAttribute("productos", dashboardService.contarProductos());
        model.addAttribute("proveedores", dashboardService.contarProveedores());
        model.addAttribute("ventasMes", dashboardService.ventasDelMes());
        model.addAttribute("stockDisponible", dashboardService.contarStockDisponible());

        return "usuario/home";  // Tu vista
    }

    @GetMapping("/usuario/perfil")
    public String perfil(Model model, Authentication auth) {

        String correo = auth.getName();
        Usuario usuario = usuarioRepository.findByCorreo(correo);

        model.addAttribute("usuario", usuario);
        model.addAttribute("titulo", "Perfil de Usuario");

        return "Usuario/perfil";
    }

}
