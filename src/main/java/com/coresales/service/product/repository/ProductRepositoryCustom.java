package com.coresales.service.product.repository;

import com.coresales.service.product.model.Product;

import java.util.List;
import java.util.Optional;

public interface ProductRepositoryCustom {
    List<Product> listarProductos();
    Product obtenerPorId(Long id);
    Product crearProducto(Product product);
    Product actualizarProducto(Long id, Product product);
    void eliminarProducto(Long id);
}
