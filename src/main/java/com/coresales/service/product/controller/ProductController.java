package com.coresales.service.product.controller;

import com.coresales.service.product.model.Product;
import com.coresales.service.product.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/productos")
@CrossOrigin(origins = "http://localhost:5173")
public class ProductController {
    private final ProductService productosService;

    public ProductController(ProductService productoService) {
        this.productosService = productoService;
    }
    @GetMapping("/listar")
    public /*ResponseEntity<*/List<Product>/*>*/ listar() {
        return /*ResponseEntity.ok(*/productosService.listar()/*)*/;
    }

    //==========================================
    // GET /api/clientes/{id}
    //==========================================
    @GetMapping("/{id}")
    public ResponseEntity<Product> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(productosService.obtenerPorId(id));
    }

    //==========================================
    // POST /api/clientes
    //==========================================

    @PostMapping("/crear")
    public ResponseEntity<Product> crear(@RequestBody Product request) {
        Product response = productosService.crear(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    //==========================================
    // PUT /api/clientes/{id}
    //==========================================
    @PutMapping("/{id}")
    public ResponseEntity<Product> actualizar(@PathVariable Long id,@RequestBody Product request) {
        Product response = productosService.actualizar(id, request);
        return ResponseEntity.ok(response);
    }

    //==========================================
    // DELETE /api/clientes/{id}
    //==========================================
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>>eliminar(@PathVariable Long id) {
        productosService.eliminar(id);
        Map<String, Object> respuesta = new HashMap<>();
        respuesta.put("status", 200);
        respuesta.put("message", "Producto eliminado correctamente");
        respuesta.put("id", id);
        return ResponseEntity.ok(respuesta);
    }

}
