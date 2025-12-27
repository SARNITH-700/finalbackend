package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Product;
import com.examly.springapp.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    @Autowired
    ProductService ps;
    @PostMapping
    public ResponseEntity<Product> saveAll(@RequestBody Product p){
        Product savedp=ps.saveAll(p);
        if(savedp!=null){
            return new ResponseEntity<>(savedp,HttpStatus.CREATED);
        }
        return new ResponseEntity<>(savedp,HttpStatus.INTERNAL_SERVER_ERROR);
    }
    @GetMapping
    public ResponseEntity<List<Product>> getAll(){
        List<Product> getp=ps.getAll();
        if(getp.isEmpty() || getp==null){
            return new ResponseEntity<>(getp,HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(getp,HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Product>getbyId(@PathVariable long id){
        Product getidp=ps.getbyId(id);
        if(getidp!=null){
            return new ResponseEntity<>(getidp,HttpStatus.OK);
        }
        return new ResponseEntity<>(getidp,HttpStatus.NOT_FOUND);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Product>put(@PathVariable long id,@RequestBody Product newp){
        Product putp=ps.put(id, newp);
        if(putp!=null){
            return new ResponseEntity<>(putp,HttpStatus.OK);
        }
        return new ResponseEntity<>(putp,HttpStatus.NOT_FOUND);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean>deletebyId(@PathVariable long id){
        boolean delp=ps.deletebyId(id);
        if(delp){
            return new ResponseEntity<>(delp,HttpStatus.OK);
        }
        return new ResponseEntity<>(delp,HttpStatus.NOT_FOUND);
    }
    
}