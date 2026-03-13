package com.klu.jpademo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.jpademo.entity.Product;
import com.klu.jpademo.repository.ProductRepository;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repo;

    public Product addProduct(Product p){
        return repo.save(p);
    }

    public Product getProduct(Long id){
        return repo.findById(id).orElse(null);
    }

    public List<Product> getAllProducts(){
        return repo.findAll();
    }

    public Product updateProduct(Long id, Product newProduct){

        Product p = repo.findById(id).orElse(null);

        if(p!=null){
            p.setPrice(newProduct.getPrice());
            p.setQuantity(newProduct.getQuantity());
            return repo.save(p);
        }

        return null;
    }

    public void deleteProduct(Long id){
        repo.deleteById(id);
    }
}