
package com.demo.Simplewebapplicatipon.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;

import com.demo.Simplewebapplicatipon.Model.Product;
import com.demo.Simplewebapplicatipon.Service.ProductService;

@RestController
public class ProductController {

    @Autowired
    ProductService service;

    @RequestMapping("/products")
    //@GetMapping("/products")
    public List getProducts() {
        return service.getProducts();
    }

    @RequestMapping("/product/{prodId}")
    public Product getProductById(@PathVariable int prodId) {
        return service.getProductById(prodId);
    }

    //@RequestMapping("/products")
    @PostMapping("/products")
    public void addProduct(@RequestBody Product prod) {
        service.addProduct(prod);
    }

    @PutMapping("/updateproduct")
    public void updateProduct(@RequestBody Product prod) {
        service.updateProduct(prod);
    }

    @DeleteMapping("/product/{prodId}")
    public void DeleteMapping(@PathVariable int prodId) {
        service.deleteProduct(prodId);
    }
}
