package com.practica.castorespractica.service;

import com.practica.castorespractica.model.Usuario;
import com.practica.castorespractica.model.dto.RespuestaLogin;
import com.practica.castorespractica.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.Optional;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository){
        this.usuarioRepository = usuarioRepository;
    }

    public RespuestaLogin validarLogin(String correo, String contrasena){

        Optional<Usuario> usuarioResponse = usuarioRepository.obtenerUsuarioPorCorreo(correo);

        if(usuarioResponse.isEmpty()){
            return RespuestaLogin.error("El correo no existe");
        }

        Usuario usuario = usuarioResponse.get();

        String hashIngresado = sha256Hex(contrasena);

        if(!hashIngresado.equalsIgnoreCase(usuario.getContrasena())){

            return RespuestaLogin.error("La contraseña es incorrecta");
        }

        return RespuestaLogin.ok(usuario);
    }

    private String sha256Hex(String contra){

        try{
            MessageDigest md = MessageDigest.getInstance("SHA-256");

            byte[] digest = md.digest(contra.getBytes(StandardCharsets.UTF_8));

            return HexFormat.of().formatHex(digest);
        }
        catch (NoSuchAlgorithmException ex){

            throw new IllegalStateException("la contraseña no coincide");
        }
    }
}
