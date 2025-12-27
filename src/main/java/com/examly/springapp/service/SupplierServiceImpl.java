package com.examly.springapp.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Supplier;

@Service
public class SupplierServiceImpl implements SupplierService {

    private List<Supplier> suppliers = new ArrayList<>();
    private int nextId = 1;

    @Override
    public Supplier addSupplier(Supplier supplier) {
        supplier.setSupplierId(nextId++);
        suppliers.add(supplier);
        return supplier;
    }

    @Override
    public List<Supplier> getAllSuppliers() {
        return suppliers;
    }

    @Override
    public Supplier getSupplierById(int id) {
        for (Supplier supplier : suppliers) {
            if (supplier.getSupplierId() == id) {
                return supplier;
            }
        }
        return null;
    }

    @Override
    public Supplier updateSupplier(int id, Supplier supplier) {
        for (int i = 0; i < suppliers.size(); i++) {
            if (suppliers.get(i).getSupplierId() == id) {
                supplier.setSupplierId(id);
                suppliers.set(i, supplier);
                return supplier;
            }
        }
        return null;
    }
}
