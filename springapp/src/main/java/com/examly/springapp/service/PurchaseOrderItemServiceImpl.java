package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.PurchaseOrderItem;
import com.examly.springapp.repository.PurchaseOrderItemRepo;

@Service
public class PurchaseOrderItemServiceImpl implements PurchaseOrderItemService {

    private final PurchaseOrderItemRepo repo;

    public PurchaseOrderItemServiceImpl(PurchaseOrderItemRepo repo) {
        this.repo = repo;
    }

    @Override
    public PurchaseOrderItem addPurchaseOrderItem(PurchaseOrderItem item) {
        return repo.save(item);
    }

    @Override
    public List<PurchaseOrderItem> getItemsByOrderId(Long orderId) {
        return repo.findByPurchaseOrder_PurchaseOrderId(orderId);
    }
}
