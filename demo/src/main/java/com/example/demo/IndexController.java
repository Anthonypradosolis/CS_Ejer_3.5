package com.example.demo;

import java.util.ArrayList;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class IndexController {
    @GetMapping({"/","/home"})
    public String saludo(
        Model model) {
        return "index";
    }
 
    @GetMapping({"/nombreUsuario/{nombreUsuario}", "/nombreUsuario"})
    public String mostarNombre(@PathVariable(required = false) String nombreUsuario, Model model) {
        if(nombreUsuario==null){
            nombreUsuario="XXX";
        }
        model.addAttribute("nombreUsuario", nombreUsuario);
        return "nombreusuario";
    }

/* 
    @GetMapping("/nombreUsuario")
    public String mostrarNombreOptional(@RequestParam(required = false) String nombreUsuario, Model model) {
        String nombre = (nombreUsuario == null || nombreUsuario.trim().isEmpty()) ? "XXX" : nombreUsuario;
        model.addAttribute("nombreUsuario", nombre);
        return "nombreusuario";
    }
    */

    @GetMapping("/palmares")
    public String mostrarPalmares(Model model) {
        ArrayList<String> titulos = new ArrayList<>();
        titulos.add("2011-12");
        titulos.add("2020-21");
        model.addAttribute("titulos", titulos);
        return "palmares";
    }

    @GetMapping("/galeria_fotos")
    public String mostrarGaleriaFotos() {
        return "galeria-fotos";
    }
    @GetMapping("/enlaces_externos")
    public String mostrarEnlacesExternos() {
        return "enlaces-externos";
    }

}
