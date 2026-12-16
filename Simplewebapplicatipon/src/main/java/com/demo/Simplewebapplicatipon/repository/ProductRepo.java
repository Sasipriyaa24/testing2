package com.demo.Simplewebapplicatipon.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demo.Simplewebapplicatipon.Model.Product;

@Repository
public interface ProductRepo extends JpaRepository<Product,Integer> {

}
