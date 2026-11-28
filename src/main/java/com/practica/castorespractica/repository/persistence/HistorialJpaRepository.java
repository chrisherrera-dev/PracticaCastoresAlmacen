package com.practica.castorespractica.repository.persistence;

import com.practica.castorespractica.model.Historial;
import com.practica.castorespractica.util.TipoMovimiento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HistorialJpaRepository extends JpaRepository<Historial, Integer> {

    List<Historial> findByTipoMovimiento(TipoMovimiento movimiento);
}
