package com.examly.springapp.service;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Supplier;
import com.examly.springapp.repository.SupplierRepo;

@Service
public class SupplierServiceImpl implements SupplierService {
    @Autowired
    SupplierRepo sr;
    @Override
    public Supplier saveAll(Supplier p) {
        return sr.save(p);
    }

    @Override
    public Supplier getbyId(long id) {
        return  sr.findById(id).orElse(null);
    }

    @Override
    public Supplier put(long id, Supplier p) {
        if(sr.existsById(id)){
            p.setSupplierId(id);
            return sr.save(p);
        }
        return null;
    }

    @Override
    public List<Supplier> getll() {
        return sr.findAll();
    }

   
    
}
