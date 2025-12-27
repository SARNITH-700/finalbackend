package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.Supplier;

public interface SupplierService {
    public Supplier saveAll(Supplier p);
    public Supplier getbyId(long id);
    public Supplier put(long id,Supplier p);
    public List<Supplier>getll();
}
