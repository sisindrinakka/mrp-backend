package com.mrp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.mrp.entity.Material;
import com.mrp.service.MaterialService;

@RestController
@RequestMapping("/api/materials")
@CrossOrigin(origins = "http://localhost:5173")
public class MaterialController {

    @Autowired
    private MaterialService service;

    @PostMapping
    public Material saveMaterial(@RequestBody Material material) {
        return service.saveMaterial(material);
    }

    @GetMapping
    public List<Material> getAllMaterials() {
        return service.getAllMaterials();
    }

    @GetMapping("/{id}")
    public Material getMaterialById(@PathVariable Long id) {
        return service.getMaterialById(id);
    }

    @PutMapping("/{id}")
    public Material updateMaterial(@PathVariable Long id,
                                   @RequestBody Material material) {
        return service.updateMaterial(id, material);
    }

    @DeleteMapping("/{id}")
    public String deleteMaterial(@PathVariable Long id) {

        service.deleteMaterial(id);

        return "Material Deleted Successfully";
    }
}