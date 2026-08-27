package com.coresales.service.product.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "Producto")
@Getter
@Setter
@NoArgsConstructor
public class Product
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ProductoId")
    private Long id;

    @Column(name = "Codigo")
    private String codigo;

    @Column(name = "Nombre")
    private String nombre;

    @Column(name = "Descripcion")
    private String descripcion;

    @Column(name = "CategoriaProductoId")
    private Integer categoriaProductoId;

    @Column(name = "MarcaId")
    private Integer marcaId;

    @Column(name = "PrecioCompra")
    private BigDecimal precioCompra;

    @Column(name = "PrecioVenta")
    private BigDecimal precioVenta;

    @Column(name = "StockMinimo")
    private Integer stockMinimo;

    @Column(name = "Activo")
    private Boolean activo;

    @Column(name = "FechaRegistro")
    private LocalDateTime fechaRegistro;
}

