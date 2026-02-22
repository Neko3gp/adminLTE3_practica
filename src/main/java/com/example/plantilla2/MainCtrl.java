package com.example.plantilla2; // Asegúrate de que este paquete coincida con el tuyo

import org.springframework.ui.Model;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainCtrl {

    @GetMapping("/")
    public String raiz(Model model) {
        
       
        Usuario usuario = new Usuario("Nicolás Paúl Nevárez Loera", "a367886@uach.mx");
        model.addAttribute("usuario", usuario);

        
        List<Orden> lista = new ArrayList<>();
        lista.add(new Orden("Sombreros"));
        lista.add(new Orden("Boinas"));
        lista.add(new Orden("Chongos samoranos"));
        lista.add(new Orden("papelerías"));
        model.addAttribute("lista", lista);
        
        
        List<String> bounce = new ArrayList<>();
        bounce.add("Hola");
        bounce.add("Bye");
        bounce.add("Arriba");
        bounce.add("Abajo");
        bounce.add("Fuera");
        model.addAttribute("bounce", bounce);
        model.addAttribute("bounceRate", "60.0%"); 
        
        
        List<Usuario> listaU = new ArrayList<>();
        listaU.add(new Usuario("josesito", "josesito@example.com"));
        listaU.add(new Usuario("panchillo", "panchillo@example.com"));
        model.addAttribute("listaU", listaU);
        
        
        List<String> listaN = new ArrayList<>();
        listaN.add("gatillo");
        listaN.add("perrito");
        listaN.add("pelonsillo");
        listaN.add("patillo");
        listaN.add("apestosillo");
        model.addAttribute("listaN", listaN);
        
        return "index";
    }
}