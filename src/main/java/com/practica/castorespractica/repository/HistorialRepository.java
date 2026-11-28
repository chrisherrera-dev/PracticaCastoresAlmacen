package com.practica.castorespractica.repository;

import com.practica.castorespractica.model.Historial;
import com.practica.castorespractica.repository.persistence.HistorialJpaRepository;
import com.practica.castorespractica.util.TipoMovimiento;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class HistorialRepository {

    private final HistorialJpaRepository historialJpaRepository;

    public HistorialRepository(HistorialJpaRepository historialJpaRepository){
        this.historialJpaRepository = historialJpaRepository;
    }

    public void guardar(Historial historial){
        historialJpaRepository.save(historial);
    }

    public List<Historial> obtenerPorMovimiento(TipoMovimiento movimiento){

        return historialJpaRepository.findByTipoMovimiento(movimiento);
    }
}
