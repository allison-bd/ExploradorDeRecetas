package com.allison.controladores;

import java.util.HashMap;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class ControladorRecetas {

    private static String[] listaRecetas = {"Pizza", "Espagueti", "Lasaña"};
    private static HashMap<String, String[]> recetasConIngredientes = new HashMap<String, String[]>();

    public ControladorRecetas() {
        String[] pizza = {"Pan", "Salsa de tomate", "Queso", "Pepperoni"};
        recetasConIngredientes.put("Pizza", pizza);
        String[] espagueti = {"Pasta", "Salsa de tomate", "Carne molida", "Queso parmesano"};
        recetasConIngredientes.put("Espagueti", espagueti);
        String[] lasaña = {"Pasta", "Salsa de tomate", "Queso", "Albahaca", "Espinaca", "Champiñones"};
        recetasConIngredientes.put("Lasaña", lasaña);
    }
    @GetMapping("/recetas")
    // Método para obtener todas las recetas
    public String obtenerTodasLasRecetas(Model model) {
        model.addAttribute("listaRecetas", listaRecetas);
        return "recetas.jsp";
    }
    
    @GetMapping("/recetas/{nombre}")
    // Método para ver detalle de una receta
    public String obtenerRecetaPorNombre(@PathVariable("nombre") String nombre, Model model) {
        if (recetasConIngredientes.containsKey(nombre)) {
            model.addAttribute("nombre", nombre);
            model.addAttribute("ingredientes", recetasConIngredientes.get(nombre));
            model.addAttribute("encontrada", true);
        } else {
            model.addAttribute("encontrada", false);
        }
        return "detalleReceta.jsp";
    }
}