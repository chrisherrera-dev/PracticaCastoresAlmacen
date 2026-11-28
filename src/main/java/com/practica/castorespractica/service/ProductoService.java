package com.practica.castorespractica.service;

import com.practica.castorespractica.model.Producto;
import com.practica.castorespractica.repository.ProductoRepository;
import com.practica.castorespractica.util.TipoMovimiento;
import com.sun.jdi.ObjectCollectedException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.awt.color.ProfileDataException;
import java.math.BigDecimal;
import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final HistorialService historialService;

    public ProductoService(ProductoRepository productoRepository, HistorialService historialService) {

        this.productoRepository = productoRepository;
        this.historialService = historialService;
    }

    public List<Producto> obtenerProductos() {

        return productoRepository.obtenerProductos();
    }

    public List<Producto> obtenerActivos() {
        return productoRepository.obtenerActivos();
    }

    public void agregar(String nombre, BigDecimal precio) {

        if(nombre.isEmpty()) throw new IllegalArgumentException("El nombre no puede estar vacio");

        if(precio.compareTo(BigDecimal.ZERO) <= 0) throw new IllegalArgumentException("El precio no puede estar vacio");

        Producto producto = new Producto();

        producto.setNombre(nombre);
        producto.setPrecio(precio);
        producto.setCantidad(0);
        producto.setActivo(true);

        productoRepository.agregar(producto);
    }

    @Transactional
    public void aumentarCantidad(Integer idProducto, int cantidad, Integer idUsuario) {

        if(idProducto == null || idProducto <= 0)
            throw new IllegalArgumentException("El idProducto no puede ser cero");

        if(cantidad <= 0)
            throw new IllegalArgumentException("La cantidad para aumentar no puede ser igual o menor a cero");

        Producto producto = productoRepository.obtenerPorId(idProducto);

        if(producto == null)
            throw new IllegalArgumentException("El producto con Id: " + idProducto + " no existe");

        int nuevaCantidad = producto.getCantidad() + cantidad;

        producto.setCantidad(nuevaCantidad);

        productoRepository.cambiarCantidad(producto);

        historialService.guardar(TipoMovimiento.Entrada, producto, idUsuario, cantidad);
    }

    public void cambiarEstatus(Integer idProducto) {

        if(idProducto == null || idProducto <= 0)
            throw new IllegalArgumentException("El id producto no puede estar vacio, ser menor o igual a cero");

        Producto producto = productoRepository.obtenerPorId(idProducto);

        if(producto == null)
            throw new IllegalArgumentException("El producto con Id " + idProducto + " no existe");

        producto.setActivo(!producto.isActivo());

        productoRepository.cambiarEstatus(producto);
    }

    @Transactional
    public void sacarProductos(Integer idProducto, Integer cantidad, Integer idUsuario) {

        if(idProducto == null || idProducto <= 0)
            throw new IllegalArgumentException("El idProducto no puede estar vacio");

        if(idUsuario == null || idUsuario <= 0)
            throw new IllegalArgumentException("El idUsuario no puede estar vacio");

        if(cantidad == null || cantidad <= 0)
            throw new IllegalArgumentException("La cantidad no puede estar vacia");


        Producto producto = productoRepository.obtenerPorId(idProducto);

        if(producto == null)
            throw new IllegalArgumentException("El producto con id " + idProducto + " esta vacio");

        if(producto.getCantidad() < cantidad){
            throw new IllegalArgumentException("La cantidad que se quiere quitar es mayor a la actual");
        }

        int nuevaCantidad = producto.getCantidad() - cantidad;

        producto.setCantidad(nuevaCantidad);

        productoRepository.cambiarCantidad(producto);

        historialService.guardar(TipoMovimiento.Salida, producto, idUsuario, cantidad);
    }
}