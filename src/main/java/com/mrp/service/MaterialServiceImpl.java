package com.mrp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mrp.entity.Material;
import com.mrp.repository.MaterialRepository;

@Service
public class MaterialServiceImpl implements MaterialService {

    @Autowired
    private MaterialRepository repository;

    @Override
    public Material saveMaterial(Material material) {
        return repository.save(material);
    }

    @Override
    public List<Material> getAllMaterials() {
        return repository.findAll();
    }

    @Override
    public Material getMaterialById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Material not found"));
    }

    @Override
    public Material updateMaterial(Long id, Material material) {

        Material existing = getMaterialById(id);

        existing.setMaterialCode(material.getMaterialCode());
        existing.setMaterialName(material.getMaterialName());
        existing.setCategory(material.getCategory());
        existing.setUnit(material.getUnit());
        existing.setPrice(material.getPrice());
        existing.setQuantity(material.getQuantity());

        return repository.save(existing);
    }

    @Override
    public void deleteMaterial(Long id) {

        Material material = getMaterialById(id);

        repository.delete(material);
    }
}