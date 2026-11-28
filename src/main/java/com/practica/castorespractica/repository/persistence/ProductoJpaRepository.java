package com.practica.castorespractica.repository.persistence;

import com.practica.castorespractica.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductoJpaRepository extends JpaRepository<Producto, Integer> {

    List<Producto> findByActivo(boolean activo);
}
