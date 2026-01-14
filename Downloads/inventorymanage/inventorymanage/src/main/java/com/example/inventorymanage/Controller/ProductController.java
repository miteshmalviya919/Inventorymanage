
package com.example.inventorymanage.Controller;

import  com.example.inventorymanage.Model.Product;
import    com.example.inventorymanage.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Import;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.inventorymanage.Service.ProductService;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private final ProductService service;

    @GetMapping("/hello")
    public String hello() {

        return "tomcat  working" ;
    }


    public ProductController(ProductService service) {

        this.service = service;
    }

    // 1Add product
    @PostMapping("/bulk")
    public Product addProduct(@RequestBody Product product) {
        return service.addProduct(product);
    }


    @PutMapping("/{id}/quantity")
    public Product updateQuantity(
            @PathVariable Long id,
            @RequestParam int quantity) {

        return service.updateQuantity(id, quantity);
    }


    @DeleteMapping("/{id}")
    public String removeProduct(@PathVariable Long id) {


        service.deleteProduct(id);
        return "Product removed successfully";

    }
    @GetMapping()
    public List<Product> getAllProducts() {
        return service.getAllProducts();
    }



}