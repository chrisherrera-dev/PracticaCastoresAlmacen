package com.practica.castorespractica.model.dto;

import com.practica.castorespractica.model.Usuario;

public record RespuestaLogin(boolean exito, String mensajeError, Usuario usuario) {


    public static RespuestaLogin ok(Usuario usuario){

        return new RespuestaLogin(true, null, usuario);
    }

    public static RespuestaLogin error(String mensajeError){
        return new RespuestaLogin(false, mensajeError, null);
    }
}

