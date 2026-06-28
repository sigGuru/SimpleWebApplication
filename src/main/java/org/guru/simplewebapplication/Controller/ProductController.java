package org.guru.simplewebapplication.Controller;


import org.guru.simplewebapplication.Model.Product;
import org.guru.simplewebapplication.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {

    @Autowired
    ProductService productService;

//    @RequestMapping("/products")
    @GetMapping("/products")
    public List<Product> getroProducts(){
        return productService.getProducts();
    }

    @GetMapping("/products/{id}")
    public Product getProductById(@PathVariable int id){
       return productService.getProductsById(id);
    }

    @PostMapping("/products")
    public void addProduct(@RequestBody Product prod){
        productService.setProducts(prod);
    }

    @PutMapping("/products")
    public void updateproduct(@RequestBody Product prod){
        productService.updateproduct(prod);
    }

    @DeleteMapping("/products/{prodId}")
    public void deleteproduct(@PathVariable int prodId){
        productService.deleteProduct(prodId);
    }

}
