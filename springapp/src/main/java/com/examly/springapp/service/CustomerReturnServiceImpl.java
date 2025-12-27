package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.CustomerReturn;
import com.examly.springapp.repository.CustomerReturnRepo;

@Service
public class CustomerReturnServiceImpl implements CustomerReturnService {

    @Autowired
    CustomerReturnRepo cr;
    @Override
    public CustomerReturn saveAll(CustomerReturn c) {
        return cr.save(c);
    }

    @Override
    public List<CustomerReturn> getAll() {
        return cr.findAll();
    }

    @Override
    public CustomerReturn getbyId(long id) {
        return cr.findById(id).orElse(null);
    }
    
}
