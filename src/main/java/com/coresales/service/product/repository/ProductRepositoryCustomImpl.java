package com.coresales.service.product.repository;

import com.coresales.service.product.model.Product;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class ProductRepositoryCustomImpl implements ProductRepositoryCustom {
    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Product> listarProductos() {
        StoredProcedureQuery query = entityManager.createStoredProcedureQuery("usp_Producto_Listar",Product.class);
        query.execute();
        return query.getResultList();
    }

    @Override
    public Product obtenerPorId(Long id) {
        StoredProcedureQuery query = entityManager.createStoredProcedureQuery("usp_Producto_ObtenerPorId",Product.class);
        query.registerStoredProcedureParameter("ProductoId", Long.class, ParameterMode.IN);
        query.setParameter("ProductoId", id);
        query.execute();
        List<Product> listProductos = query.getResultList();

        return listProductos.isEmpty() ? null : listProductos.get(0);
    }

    @Override
    public Product crearProducto(Product product) {
        StoredProcedureQuery query = entityManager.createStoredProcedureQuery("usp_Producto_Insertar",Product.class);
        //Registramos todos los par�metros que necesita recibir el Stored Procedure
        query.registerStoredProcedureParameter("Codigo", String.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("Nombre", String.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("Descripcion", String.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("CategoriaProductoId", Integer.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("MarcaId", Integer.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("PrecioCompra", BigDecimal.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("PrecioVenta", BigDecimal.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("StockMinimo", Integer.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("StockInicial", Integer.class, ParameterMode.IN);

        //Seteamos los valores para cada par�metro
        query.setParameter("Codigo",  product.getCodigo());
        query.setParameter("Nombre",    product.getNombre());
        query.setParameter("Descripcion",   product.getDescripcion());
        query.setParameter("CategoriaProductoId"    ,product.getCategoriaProductoId());
        query.setParameter("MarcaId",   product.getMarcaId());
        query.setParameter("PrecioCompra",   product. getPrecioCompra());
        query.setParameter("PrecioVenta",    product.getPrecioVenta());
        query.setParameter("StockMinimo",    product.getStockMinimo());
        query.setParameter("StockInicial",    0);
        query.execute();
        List<Product> lisProductos = query.getResultList();
        return lisProductos.isEmpty() ? null : lisProductos.get(0);
    }

    @Override
    public Product actualizarProducto(Long id, Product product) {
        StoredProcedureQuery query = entityManager.createStoredProcedureQuery("usp_Producto_Actualizar",Product.class);
        //Registramos todos los par�metros que necesita recibir el Stored Procedure
        query.registerStoredProcedureParameter("ProductoId", Integer.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("Codigo", String.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("Nombre", String.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("Descripcion", String.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("CategoriaProductoId", Integer.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("MarcaId", Integer.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("PrecioCompra", BigDecimal.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("PrecioVenta", BigDecimal.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("StockMinimo", Integer.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("StockInicial", Integer.class, ParameterMode.IN);

        //Seteamos los valores para cada par�metro
        query.setParameter("ProductoId", id);
        query.setParameter("Codigo",  product.getCodigo());
        query.setParameter("Nombre",    product.getNombre());
        query.setParameter("Descripcion",   product.getDescripcion());
        query.setParameter("CategoriaProductoId"    ,product.getCategoriaProductoId());
        query.setParameter("MarcaId",   product.getMarcaId());
        query.setParameter("PrecioCompra",   product. getPrecioCompra());
        query.setParameter("PrecioVenta",    product.getPrecioVenta());
        query.setParameter("StockMinimo",    product.getStockMinimo());
        query.setParameter("StockInicial",    0);
        query.execute();
        List<Product> lisProductos = query.getResultList();
        return lisProductos.isEmpty() ? null : lisProductos.get(0);
    }

    @Override
    public void eliminarProducto(Long id) {
        StoredProcedureQuery query = entityManager.createStoredProcedureQuery("usp_Producto_Eliminar");

        query.registerStoredProcedureParameter("ProductoId", Integer.class, ParameterMode.IN);
        query.setParameter("ProductoId", id);

        query.execute();

    }
}
