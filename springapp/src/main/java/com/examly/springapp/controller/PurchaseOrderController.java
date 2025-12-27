package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.PurchaseOrder;
import com.examly.springapp.service.PurchaseOrderService;

@RestController
@RequestMapping("/api/purchase-orders")
public class PurchaseOrderController {
    @Autowired
    PurchaseOrderService ps;
    @PostMapping
    public ResponseEntity<PurchaseOrder> saveAll(@RequestBody PurchaseOrder p){
        PurchaseOrder savedp=ps.saveAll(p);
        if(savedp!=null){
            return new ResponseEntity<>(savedp,HttpStatus.CREATED);
        }
        return new ResponseEntity<>(savedp,HttpStatus.INTERNAL_SERVER_ERROR);
    }
    @GetMapping
    public ResponseEntity<List<PurchaseOrder>> getAll(){
        List<PurchaseOrder> getp=ps.getAll();
        if(getp.isEmpty() || getp==null){
            return new ResponseEntity<>(getp,HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(getp,HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<PurchaseOrder>getbyId(@PathVariable long id){
        PurchaseOrder getidp=ps.getbyId(id);
        if(getidp!=null){
            return new ResponseEntity<>(getidp,HttpStatus.OK);
        }
        return new ResponseEntity<>(getidp,HttpStatus.NOT_FOUND);
    }
    @PutMapping("/{id}")
    public ResponseEntity<PurchaseOrder>put(@PathVariable long id,@RequestBody PurchaseOrder newp){
        PurchaseOrder putp=ps.put(id, newp);
        if(putp!=null){
            return new ResponseEntity<>(putp,HttpStatus.OK);
        }
        return new ResponseEntity<>(putp,HttpStatus.NOT_FOUND);
    }
}
