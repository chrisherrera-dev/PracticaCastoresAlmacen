package com.practica.castorespractica.util;

public enum Roles {

    ADMINISTRADOR(1), ALMACENISTA(2);

    private final int id;

    Roles(int id){
        this.id = id;
    }

    public int getId(){
        return this.id;
    }

}
