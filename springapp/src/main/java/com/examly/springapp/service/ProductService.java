package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.Product;

public interface ProductService {
    public Product saveAll(Product p);
    public List<Product> getAll();
    public Product getbyId(long id);
    public Product put(long id,Product p);
    public boolean deletebyId(long id);
}
