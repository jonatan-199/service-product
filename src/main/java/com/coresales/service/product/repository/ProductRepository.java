package com.coresales.service.product.repository;

import com.coresales.service.product.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long>, ProductRepositoryCustom {
    Optional<Product> findByCodigo(String Codigo);
    boolean existsByCodigo(String Codigo);
}
