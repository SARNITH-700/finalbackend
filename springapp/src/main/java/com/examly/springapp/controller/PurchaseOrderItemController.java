package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.PurchaseOrderItem;
import com.examly.springapp.service.PurchaseOrderItemService;

@RestController
@RequestMapping("/api/purchase-order-items")
public class PurchaseOrderItemController {
    @Autowired
    PurchaseOrderItemService ps;

    @PostMapping
    public ResponseEntity<PurchaseOrderItem> addPurchaseOrderItem(@RequestBody PurchaseOrderItem item) {
        PurchaseOrderItem savedp=ps.addPurchaseOrderItem(item);
        if(savedp!=null){
            return new ResponseEntity<>(savedp,HttpStatus.CREATED);
        }
        return new ResponseEntity<>(savedp,HttpStatus.INTERNAL_SERVER_ERROR);
    }
    @GetMapping("/order/{id}")
    public ResponseEntity<List<PurchaseOrderItem>> getItemsByOrderId(@PathVariable Long id) {
        List<PurchaseOrderItem> getp=ps.getItemsByOrderId(id);
        if(!getp.isEmpty()){
            return new ResponseEntity<>(getp,HttpStatus.OK);
        }
        return new ResponseEntity<>(getp,HttpStatus.NOT_FOUND);
    }
}
