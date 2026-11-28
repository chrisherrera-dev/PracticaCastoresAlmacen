package com.practica.castorespractica.model;

import com.practica.castorespractica.util.TipoMovimiento;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Table(name = "Historial")
@Entity
@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
public class Historial {

    @Id
    @Column(name = "idHistorial")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idHistorial;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipoMovimiento")
    private TipoMovimiento tipoMovimiento;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idProducto")
    private Producto producto;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idUsuario")
    private Usuario usuario;

    @Column(name = "cantidad")
    private Integer cantidad;

    @Column(name = "fechaOcurrencia")
    private LocalDateTime fechaOcurrencia;
}
