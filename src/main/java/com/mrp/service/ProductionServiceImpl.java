package com.mrp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mrp.entity.Production;
import com.mrp.repository.ProductionRepository;

@Service
public class ProductionServiceImpl implements ProductionService {

    @Autowired
    private ProductionRepository repository;

    @Override
    public Production saveProduction(Production production) {
        return repository.save(production);
    }

    @Override
    public List<Production> getAllProduction() {
        return repository.findAll();
    }

    @Override
    public Production getProductionById(Long id) {

        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Production Not Found"));

    }

    @Override
    public Production updateProduction(Long id, Production production) {

        Production existing = getProductionById(id);

        existing.setProductName(production.getProductName());
        existing.setQuantity(production.getQuantity());
        existing.setStartDate(production.getStartDate());
        existing.setEndDate(production.getEndDate());
        existing.setStatus(production.getStatus());

        return repository.save(existing);
    }

    @Override
    public void deleteProduction(Long id) {

        Production production = getProductionById(id);

        repository.delete(production);

    }

}