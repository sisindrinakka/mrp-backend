package com.mrp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mrp.entity.Bom;
import com.mrp.repository.BomRepository;

@Service
public class BomServiceImpl implements BomService {

    @Autowired
    private BomRepository repository;

    @Override
    public Bom saveBom(Bom bom) {
        return repository.save(bom);
    }

    @Override
    public List<Bom> getAllBom() {
        return repository.findAll();
    }

    @Override
    public Bom getBomById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("BOM Not Found"));
    }

    @Override
    public Bom updateBom(Long id, Bom bom) {

        Bom existing = getBomById(id);

        existing.setProductName(bom.getProductName());
        existing.setMaterialName(bom.getMaterialName());
        existing.setQuantityRequired(bom.getQuantityRequired());
        existing.setUnit(bom.getUnit());

        return repository.save(existing);
    }

    @Override
    public void deleteBom(Long id) {

        Bom bom = getBomById(id);

        repository.delete(bom);
    }
}