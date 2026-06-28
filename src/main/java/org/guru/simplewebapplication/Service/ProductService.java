package org.guru.simplewebapplication.Service;

import org.guru.simplewebapplication.Model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class ProductService {

     List<Product> products = new ArrayList<>(Arrays.asList(
                             new Product(101, "iqoo", 28000),
                             new Product(102, "hp laptop", 40000),
                             new Product(103, "ps5", 80000))) ;

    public List<Product> getProducts() {
        return products;
    }

    public Product getProductsById(int id) {
        return products.stream().filter(p -> p.getProdId() == id).findFirst().get();
    }

    public void setProducts(Product prod){
        products.add(prod);
    }

    public void updateproduct(Product prod) {
        for(Product product : products ){
            if(product.getProdId() == prod.getProdId()){
                products.set(products.indexOf(product), prod);
            }
        }
    }

    public void deleteProduct(int prodId) {

        products.removeIf(product -> product.getProdId() == prodId);
    }
}
