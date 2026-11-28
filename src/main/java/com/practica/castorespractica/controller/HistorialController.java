package com.practica.castorespractica.controller;

import com.practica.castorespractica.model.Historial;
import com.practica.castorespractica.service.HistorialService;
import com.practica.castorespractica.util.ErrorMessages;
import com.practica.castorespractica.util.Roles;
import com.practica.castorespractica.util.TipoMovimiento;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class HistorialController {

    private final HistorialService historialService;

    public HistorialController(HistorialService historialService){
        this.historialService = historialService;
    }

    @GetMapping("/historial")
    public String historial(@RequestParam(required = false) TipoMovimiento tipoMovimiento, HttpSession session, RedirectAttributes redirectAttributes, Model model){

        if((Integer) session.getAttribute("idRol") == Roles.ALMACENISTA.getId()){

            redirectAttributes.addFlashAttribute("error", ErrorMessages.SIN_PERMISO_PANTALLA_HISTORIAL);

            return "redirect:/menu";
        }

        List<Historial> historiales = historialService.obtenerPorMovimiento(tipoMovimiento == null ? TipoMovimiento.Entrada : tipoMovimiento);

        model.addAttribute("historiales", historiales);
        model.addAttribute("tipoMovimiento", tipoMovimiento);
        return "historial";
    }
}
