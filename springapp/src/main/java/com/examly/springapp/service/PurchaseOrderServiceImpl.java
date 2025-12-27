package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.PurchaseOrder;
import com.examly.springapp.repository.PurchaseOrderRepo;

@Service
public class PurchaseOrderServiceImpl implements PurchaseOrderService {

    @Autowired
    PurchaseOrderRepo pr;
    @Override
    public PurchaseOrder saveAll(PurchaseOrder p) {
        return pr.save(p);
    }

    @Override
    public List<PurchaseOrder> getAll() {
        return pr.findAll();
    }

    @Override
    public PurchaseOrder getbyId(long id) {
        return pr.findById(id).orElse(null);
    }

    @Override
    public PurchaseOrder put(long id,PurchaseOrder newP) {
        if(pr.existsById(id)){
            newP.setPurchaseOrderId(id);
            return pr.save(newP);
        }
        return null;
    }
    
}
