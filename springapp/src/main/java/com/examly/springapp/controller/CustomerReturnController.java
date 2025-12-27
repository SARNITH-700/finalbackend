package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.CustomerReturn;
import com.examly.springapp.service.CustomerReturnService;


@RestController
@RequestMapping(path="/api/customer-returns")
public class CustomerReturnController {
    @Autowired
    CustomerReturnService cs;
    @PostMapping
    public ResponseEntity<CustomerReturn> saveAll(@RequestBody CustomerReturn c){
        CustomerReturn savedp=cs.saveAll(c);
        if(savedp!=null){
            return new ResponseEntity<>(savedp,HttpStatus.CREATED);
        }
        return new ResponseEntity<>(savedp,HttpStatus.INTERNAL_SERVER_ERROR);
    }
    @GetMapping
    public ResponseEntity<List<CustomerReturn>> getAll(){
        List<CustomerReturn> getp=cs.getAll();
        if(getp.isEmpty() || getp==null){
            return new ResponseEntity<>(getp,HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(getp,HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<CustomerReturn>getbyId(@PathVariable long id){
        CustomerReturn getidp=cs.getbyId(id);
        if(getidp!=null){
            return new ResponseEntity<>(getidp,HttpStatus.OK);
        }
        return new ResponseEntity<>(getidp,HttpStatus.NOT_FOUND);
    }
}
