package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.PurchaseOrder;

public interface PurchaseOrderService {
    public PurchaseOrder saveAll(PurchaseOrder p);
    public List<PurchaseOrder> getAll();
    public PurchaseOrder getbyId(long id);
    public PurchaseOrder put(long id,PurchaseOrder p);
}
