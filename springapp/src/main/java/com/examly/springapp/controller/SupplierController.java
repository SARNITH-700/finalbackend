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

import com.examly.springapp.model.Supplier;
import com.examly.springapp.service.SupplierService;

@RestController
@RequestMapping("/api/suppliers")
public class SupplierController {
    @Autowired
    SupplierService ss;
    @PostMapping
    public ResponseEntity<Supplier> saveAll(@RequestBody Supplier p){
        Supplier savedp=ss.saveAll(p);
        if(savedp!=null){
            return new ResponseEntity<>(savedp,HttpStatus.CREATED);
        }
        return new ResponseEntity<>(savedp,HttpStatus.INTERNAL_SERVER_ERROR);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Supplier>getbyId(@PathVariable long id){
        Supplier getidp=ss.getbyId(id);
        if(getidp!=null){
            return new ResponseEntity<>(getidp,HttpStatus.OK);
        }
        return new ResponseEntity<>(getidp,HttpStatus.NOT_FOUND);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Supplier>put(@PathVariable long id,@RequestBody Supplier newp){
        Supplier putp=ss.put(id, newp);
        if(putp!=null){
            return new ResponseEntity<>(putp,HttpStatus.OK);
        }
        return new ResponseEntity<>(putp,HttpStatus.NOT_FOUND);
    }
    @GetMapping
    public ResponseEntity<List<Supplier>> getAll(){
        List<Supplier> getp=ss.getll();
        if(getp.isEmpty() || getp==null){
            return new ResponseEntity<>(getp,HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(getp,HttpStatus.OK);
    }
}
