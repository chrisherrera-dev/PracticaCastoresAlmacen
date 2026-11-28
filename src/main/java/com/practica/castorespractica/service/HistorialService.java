package com.practica.castorespractica.service;

import com.practica.castorespractica.model.Historial;
import com.practica.castorespractica.model.Producto;
import com.practica.castorespractica.model.Usuario;
import com.practica.castorespractica.repository.HistorialRepository;
import com.practica.castorespractica.repository.ProductoRepository;
import com.practica.castorespractica.repository.UsuarioRepository;
import com.practica.castorespractica.repository.persistence.HistorialJpaRepository;
import com.practica.castorespractica.util.TipoMovimiento;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class HistorialService {

    private final HistorialRepository historialRepository;
    private final UsuarioRepository usuarioRepository;

    public HistorialService(HistorialRepository historialRepository, ProductoRepository productoRepository, UsuarioRepository usuarioRepository){

        this.historialRepository = historialRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public void guardar(TipoMovimiento movimiento, Producto producto, Integer idUsuario, Integer cantidad){

        if(producto == null)
            throw new IllegalArgumentException("El producto no puede estar vacio");

        if(idUsuario == null || idUsuario <= 0)
            throw new IllegalArgumentException("El idUusario no puede ser menor o igual a cero");

        if(cantidad == null || cantidad <= 0)
            throw new IllegalArgumentException("La cantidad no puede ser menor o igual a cero");


        Historial nuevoHistorial = new Historial();
        Usuario usuario = usuarioRepository.obtenerPorId(idUsuario);

        nuevoHistorial.setTipoMovimiento(movimiento);
        nuevoHistorial.setProducto(producto);
        nuevoHistorial.setUsuario(usuario);
        nuevoHistorial.setCantidad(cantidad);
        nuevoHistorial.setFechaOcurrencia(LocalDateTime.now());

        historialRepository.guardar(nuevoHistorial);
    }

    public List<Historial> obtenerPorMovimiento(TipoMovimiento movimiento){

        return historialRepository.obtenerPorMovimiento(movimiento);
    }
}

