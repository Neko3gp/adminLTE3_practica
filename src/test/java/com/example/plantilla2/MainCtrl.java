package com.exaample.prueba_template; // Asegúrate de que este paquete coincida con el tuyo

import org.springframework.ui.Model;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainCtrl {

    @GetMapping("/")
    public String raiz(Model model) {
        
        // 1. Usuario principal (Tom Brady)
        Usuario usuario = new Usuario("Tom Brady", "tom@example.com");
        model.addAttribute("usuario", usuario);

        // 2. Órdenes (Bolsas, Tazas...)
        List<Orden> lista = new ArrayList<>();
        lista.add(new Orden("Bolsas"));
        lista.add(new Orden("Tazas"));
        lista.add(new Orden("Camisetas"));
        lista.add(new Orden("Carpetas"));
        model.addAttribute("lista", lista);
        
        // 3. Bounce Rate (Salio, Entro...)
        List<String> bounce = new ArrayList<>();
        bounce.add("Salio");
        bounce.add("Salio");
        bounce.add("Entro");
        bounce.add("Entro");
        bounce.add("Salio");
        model.addAttribute("bounce", bounce);
        model.addAttribute("bounceRate", "60.0%"); // Pasamos el porcentaje exacto de tu foto
        
        // 4. Usuarios Registrados (Maria Gonzales)
        List<Usuario> listaU = new ArrayList<>();
        listaU.add(new Usuario("Maria Gonzales", "maria@example.com"));
        model.addAttribute("listaU", listaU);
        
        // 5. Visitantes Únicos (Jack Ross, Nick Russo)
        List<String> listaN = new ArrayList<>();
        listaN.add("Jack Ross");
        listaN.add("Nick Russo");
        model.addAttribute("listaN", listaN);
        
        return "index";
    }
}