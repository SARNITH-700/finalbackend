package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.CustomerReturn;

public interface CustomerReturnService {
    public CustomerReturn saveAll(CustomerReturn c);
    public List<CustomerReturn> getAll();
    public CustomerReturn getbyId(long id);
}
