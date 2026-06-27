package com.mrp.service;

import java.util.List;

import com.mrp.entity.Material;

public interface MaterialService {

    Material saveMaterial(Material material);

    List<Material> getAllMaterials();

    Material getMaterialById(Long id);

    Material updateMaterial(Long id, Material material);

    void deleteMaterial(Long id);
}