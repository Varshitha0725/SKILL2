package com.klu.jpademo.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.klu.jpademo.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

}
