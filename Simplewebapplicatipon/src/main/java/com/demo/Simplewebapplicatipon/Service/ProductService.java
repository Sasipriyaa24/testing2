package com.demo.Simplewebapplicatipon.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.Simplewebapplicatipon.Model.Product;
import com.demo.Simplewebapplicatipon.repository.ProductRepo;

@Service
public class ProductService {
	@Autowired
	ProductRepo repo;
    /*List<Product> products = new ArrayList<>(Arrays.asList(
        new Product(101, "phone", 20000),
        new Product(102, "samsung", 30000),
        new Product(103, "huawei", 50000)
    ));*/

    public List<Product> getProducts() {
        //return products;
    	return repo.findAll();
    }

    public Product getProductById(int prodId) {
        // TODO Auto-generated method stub
        // return null;

       /* return products.stream()
                .filter(p -> p.getPid() == prodId)
                .findFirst()
                .get();*/
    	return repo.findById(prodId).orElse(new Product());
    }

    public void addProduct(Product prod) {
       // products.add(prod);
    	repo.save(prod);
    }

    public void updateProduct(Product prod) {
        // TODO Auto-generated method stub

        /*int index = 0;

        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getPid() == prod.getPid()) {
                index = i;
            }
        }

        products.set(index, prod);*/
    	repo.save(prod);
    }

    public void deleteProduct(int prodId) {
        // TODO Auto-generated method stub

       /* int index = 0;

        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getPid() == prodId) {
                index = i;
            }
        }

        products.remove(index);*/
    	repo.deleteById(prodId);
    }
}
