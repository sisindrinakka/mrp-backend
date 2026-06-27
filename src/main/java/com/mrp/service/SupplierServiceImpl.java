package com.mrp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mrp.entity.Supplier;
import com.mrp.repository.SupplierRepository;

@Service
public class SupplierServiceImpl implements SupplierService {

    @Autowired
    private SupplierRepository repository;

    @Override
    public Supplier saveSupplier(Supplier supplier) {
        return repository.save(supplier);
    }

    @Override
    public List<Supplier> getAllSuppliers() {
        return repository.findAll();
    }

    @Override
    public Supplier getSupplierById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Supplier Not Found"));
    }

    @Override
    public Supplier updateSupplier(Long id, Supplier supplier) {

        Supplier existing = getSupplierById(id);

        existing.setSupplierName(supplier.getSupplierName());
        existing.setEmail(supplier.getEmail());
        existing.setPhone(supplier.getPhone());
        existing.setAddress(supplier.getAddress());
        existing.setCity(supplier.getCity());
        existing.setCountry(supplier.getCountry());
        existing.setGstNumber(supplier.getGstNumber());

        return repository.save(existing);
    }

    @Override
    public void deleteSupplier(Long id) {

        Supplier supplier = getSupplierById(id);

        repository.delete(supplier);
    }
}