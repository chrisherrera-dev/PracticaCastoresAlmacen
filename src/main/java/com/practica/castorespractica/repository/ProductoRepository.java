package com.practica.castorespractica.repository;

import com.practica.castorespractica.model.Producto;
import com.practica.castorespractica.repository.persistence.ProductoJpaRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ProductoRepository {

    private final ProductoJpaRepository productoJpaRepository;

    public ProductoRepository(ProductoJpaRepository productoJpaRepository){
        this.productoJpaRepository = productoJpaRepository;
    }

    public Producto obtenerPorId(Integer idProducto){

        return productoJpaRepository.getReferenceById(idProducto);
    }

    public List<Producto> obtenerProductos(){

        return productoJpaRepository.findAll();
    }

    public List<Producto> obtenerActivos(){

        return productoJpaRepository.findByActivo(true);
    }

    public void agregar(Producto producto){

        productoJpaRepository.save(producto);
    }

    public void cambiarCantidad(Producto producto){

        productoJpaRepository.save(producto);
    }

    public void cambiarEstatus(Producto producto){
        productoJpaRepository.save(producto);
    }
}

