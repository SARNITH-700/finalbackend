package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Product;
import com.examly.springapp.repository.ProductRepo;

@Service
public class ProductServiceImpl implements ProductService{
    @Autowired
    ProductRepo pr;
    @Override
    public Product saveAll(Product p) {
        return pr.save(p);
    }

    @Override
    public List<Product> getAll() {
        return pr.findAll();
    }

    @Override
    public Product getbyId(long id) {
        return pr.findById(id).orElse(null);
    }

    @Override
    public Product put(long id,Product newP) {
        if(pr.existsById(id)){
            newP.setProductId(id);
            return pr.save(newP);
        }
        return null;
    }

    @Override
    public boolean deletebyId(long id) {
        if(!pr.existsById(id)){
            return false;
        }
        pr.deleteById(id);
        return true;
    }
    
}
