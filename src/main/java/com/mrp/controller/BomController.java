package com.mrp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.mrp.entity.Bom;
import com.mrp.service.BomService;

@RestController
@RequestMapping("/api/bom")
@CrossOrigin(origins = "http://localhost:5173")
public class BomController {

    @Autowired
    private BomService service;

    @PostMapping
    public Bom saveBom(@RequestBody Bom bom) {
        return service.saveBom(bom);
    }

    @GetMapping
    public List<Bom> getAllBom() {
        return service.getAllBom();
    }

    @GetMapping("/{id}")
    public Bom getBomById(@PathVariable Long id) {
        return service.getBomById(id);
    }

    @PutMapping("/{id}")
    public Bom updateBom(@PathVariable Long id,
                         @RequestBody Bom bom) {
        return service.updateBom(id, bom);
    }

    @DeleteMapping("/{id}")
    public String deleteBom(@PathVariable Long id) {
        service.deleteBom(id);
        return "BOM Deleted Successfully";
    }
}