package com.practica.castorespractica.controller;

import com.practica.castorespractica.model.Producto;
import com.practica.castorespractica.service.ProductoService;
import com.practica.castorespractica.util.ErrorMessages;
import com.practica.castorespractica.util.Roles;
import jakarta.servlet.http.HttpSession;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;
import java.util.List;

@Controller
public class InventarioController {

    private final ProductoService productoService;

    public InventarioController(ProductoService productoService){

        this.productoService = productoService;
    }

    @GetMapping("/inventario")
    public String obtenerTodos(HttpSession session, Model model ){

        if(session.getAttribute("nombre") == null) return "redirect:/inicioSesion";

        List<Producto> productos = productoService.obtenerProductos();

        model.addAttribute("productos", productos);

        return "inventario";
    }

    @PostMapping("/agregarProducto")
    public String agregar(@RequestParam String nombre, @RequestParam BigDecimal precio, HttpSession session, RedirectAttributes redirectAttributes){

        if((Integer)session.getAttribute("idRol") == Roles.ALMACENISTA.getId()){

            redirectAttributes.addFlashAttribute("error", ErrorMessages.SIN_PERMISO_AGREGAR_PRODUCTOS);
            return "redirect:/inventario";
        }

        try{

            productoService.agregar(nombre, precio);
        }
        catch (IllegalArgumentException ex){

            redirectAttributes.addFlashAttribute("error", ex.getMessage());
            return "redirect:/inventario";
        }

        return "redirect:/inventario";
    }

    @PostMapping("/aumentarInventario")
    public String aumentarInventario(@RequestParam Integer idProducto, @RequestParam Integer cantidad, HttpSession session, RedirectAttributes redirectAttributes){

        if((Integer) session.getAttribute("idRol") == Roles.ALMACENISTA.getId()){

            redirectAttributes.addFlashAttribute("error", ErrorMessages.SIN_PERMISO_AUMENTAR_INVENTARIO);
            return "redirect:/inventario";
        }

        try{

            productoService.aumentarCantidad(idProducto, cantidad, (Integer) session.getAttribute("idUsuario"));
        }
        catch (IllegalArgumentException ex){
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
            return "redirect:/inventario";
        }

        return "redirect:/inventario";
    }

    @PostMapping("/cambiarEstatus")
    public String cambiarEstatus(@RequestParam Integer idProducto, HttpSession session, RedirectAttributes redirectAttributes){

        if((Integer) session.getAttribute("idRol") == Roles.ALMACENISTA.getId()){

            redirectAttributes.addFlashAttribute("error", ErrorMessages.SIN_PERMISO_CAMBIAR_ESTATUS);
            return "redirect:/inventario";
        }

        try{

            productoService.cambiarEstatus(idProducto);
        }
        catch (IllegalArgumentException ex){
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
            return "redirect:/inventario";
        }

        return "redirect:/inventario";
    }
}


