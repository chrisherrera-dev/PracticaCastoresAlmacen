package com.practica.castorespractica.controller;

import com.practica.castorespractica.model.Producto;
import com.practica.castorespractica.repository.ProductoRepository;
import com.practica.castorespractica.service.ProductoService;
import com.practica.castorespractica.util.ErrorMessages;
import com.practica.castorespractica.util.Roles;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.management.relation.Role;
import java.util.List;

@Controller
public class SalidaProductos {

    private final ProductoService productoService;

    public SalidaProductos(ProductoService productoService){
        this.productoService = productoService;
    }

    @GetMapping("/salidaProductos")
    public String salidaProductos(HttpSession session, RedirectAttributes redirectAttributes, Model model){

        if((Integer) session.getAttribute("idRol") == Roles.ADMINISTRADOR.getId()){

            redirectAttributes.addFlashAttribute("error", ErrorMessages.SIN_PERMISP_PANTALLA_SALIDA_PRODUCTOS);

            return "redirect:/menu";
        }

        List<Producto> productos = productoService.obtenerActivos();

        model.addAttribute("productos", productos);

        return "salidaProductos";
    }

    @PostMapping("/sacarProductos")
    public String sacarProductos(@RequestParam Integer idProducto, @RequestParam Integer cantidad, HttpSession session, RedirectAttributes redirectAttributes){

        if((Integer) session.getAttribute("idRol") == Roles.ADMINISTRADOR.getId()){
            return "redirect:/menu";
        }

        try{

            productoService.sacarProductos(idProducto, cantidad, (Integer) session.getAttribute("idUsuario"));
        }
        catch (IllegalArgumentException ex){

            redirectAttributes.addFlashAttribute("error", ErrorMessages.CANTIDAD_A_SACAR_MAYOR_A_ACTUAL);

            return "redirect:/salidaProductos";
        }

        return "redirect:/salidaProductos";
    }

}
