package com.practica.castorespractica.controller;


import com.practica.castorespractica.model.Usuario;
import com.practica.castorespractica.model.dto.RespuestaLogin;
import com.practica.castorespractica.service.UsuarioService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
public class LoginController {

    private final UsuarioService usuarioService;

    public LoginController(UsuarioService usuarioService){
        this.usuarioService = usuarioService;
    }

    @GetMapping("/inicioSesion")
    public String mostrarLogin(){

        return "login";
    }

    @PostMapping("/validarLogin")
    public String validarLogin(@RequestParam String correo, @RequestParam String contrasena, HttpSession session, RedirectAttributes redirectAttributes){

        RespuestaLogin respuestaLogin = usuarioService.validarLogin(correo, contrasena);

        if(!respuestaLogin.exito()){
            redirectAttributes.addFlashAttribute("error", respuestaLogin.mensajeError());
            return "redirect:/inicioSesion";
        }

        Usuario usuario = respuestaLogin.usuario();

        session.setAttribute("idUsuario", usuario.getIdUsuario());
        session.setAttribute("nombre", usuario.getNombre());
        session.setAttribute("idRol", usuario.getIdRol());

        return "redirect:/menu";
    }
}
