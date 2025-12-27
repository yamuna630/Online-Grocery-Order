package com.examly.springapp.service;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.CustomerReturn;

@Service
public class CustomerReturnServiceImpl implements CustomerReturnService {

    private List<CustomerReturn> customerReturns = new ArrayList<>();
    private int nextId = 1;

    @Override
    public CustomerReturn addCustomerReturn(CustomerReturn customerReturn) {
        customerReturn.setCustomerReturnId(nextId++);
        customerReturns.add(customerReturn);
        return customerReturn;
    }

    @Override
    public List<CustomerReturn> getAllCustomerReturns() {
        return customerReturns;
    }

    @Override
    public CustomerReturn getCustomerReturnById(int id) {
        for (CustomerReturn customerReturn : customerReturns) {
            if (customerReturn.getCustomerReturnId() == id) {
                return customerReturn;
            }
        }
        return null;
    }
}