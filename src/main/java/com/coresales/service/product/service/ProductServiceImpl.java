package com.coresales.service.product.service;

import com.coresales.service.product.exception.ProductoExistenteException;
import com.coresales.service.product.exception.ProductoNoEncontradoException;
import com.coresales.service.product.model.Product;
import com.coresales.service.product.repository.ProductRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productoRepository;

    public ProductServiceImpl(ProductRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Product> listar() {
        return new ArrayList<>(productoRepository.listarProductos());
    }

    @Override
    public Product obtenerPorId(Long id) {
        return productoRepository.obtenerPorId(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Product crear(Product producto) {
        if (productoRepository.existsByCodigo(producto.getCodigo())) {
            //throw new IllegalArgumentException(
            //        "El código " + producto.getCodigo() + " ya existe"
            //);
            throw new ProductoExistenteException(
                    "El producto con código %s ya existe"
                            .formatted(producto.getCodigo())
            );

         }

        if (producto.getActivo() == null) {
            producto.setActivo(true);
        }

        Product guardado = productoRepository.crearProducto(producto);

        return guardado;
    }

    @Override
    @Transactional(readOnly = true)
    public Product actualizar(Long id, Product producto) {
        Product productoBusqueda =productoRepository.obtenerPorId(id);
        if (productoBusqueda == null) {
            throw new ProductoNoEncontradoException(
                    "El producto con id %s no existe"
                            .formatted(id)
            );
        }
        if (!producto.getCodigo().equals(productoBusqueda.getCodigo())  &&
                productoRepository.existsByCodigo(producto.getCodigo())) {
            throw new ProductoExistenteException(
                    "El producto con código %s ya existe"
                            .formatted(producto.getCodigo())
            );
        }

        producto.setFechaRegistro(productoBusqueda.getFechaRegistro());
        Product actualizado = productoRepository.actualizarProducto(id,producto);
        return actualizado;    }

    @Override
    @Transactional(readOnly = true)
    public void eliminar(Long id) {
        Product productoBusqueda =productoRepository.obtenerPorId(id);
        if (productoBusqueda == null) {
            throw new ProductoNoEncontradoException(
                    "El producto con id %s no existe"
                            .formatted(id)
            );
        }
        productoRepository.eliminarProducto(id);
    }


}
