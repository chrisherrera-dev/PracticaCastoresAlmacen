package com.practica.castorespractica.util;

public class ErrorMessages {

    private ErrorMessages(){}

    public static final String SIN_PERMISO_AGREGAR_PRODUCTOS = "El usuario con Rol Almacenista no puede agregar productos";
    public static final String SIN_PERMISO_AUMENTAR_INVENTARIO = "El usuario con Rol Almacenista no puede aumentar el inventario";
    public static final String SIN_PERMISO_CAMBIAR_ESTATUS = "El usuario con Rol Almacenista no puede cambiar el estatus";
    public static final String SIN_PERMISP_PANTALLA_SALIDA_PRODUCTOS = "El usuario con Rol Administrador no puede entrar a la pantalla de Salida de Productos";
    public static final String CANTIDAD_A_SACAR_MAYOR_A_ACTUAL = "La cantidad de producto que se intento sacar es mayor a la que se tiene";
    public static final String SIN_PERMISO_PANTALLA_HISTORIAL = "El usuario con rol de Almacenista no puede ver el historial";
}
