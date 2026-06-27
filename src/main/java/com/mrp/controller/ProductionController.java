package com.mrp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.mrp.entity.Production;
import com.mrp.service.ProductionService;

@RestController
@RequestMapping("/api/production")
@CrossOrigin(origins = "http://localhost:5173")
public class ProductionController {

    @Autowired
    private ProductionService service;

    @PostMapping
    public Production saveProduction(@RequestBody Production production){
        return service.saveProduction(production);
    }

    @GetMapping
    public List<Production> getAllProduction(){
        return service.getAllProduction();
    }

    @GetMapping("/{id}")
    public Production getProductionById(@PathVariable Long id){
        return service.getProductionById(id);
    }

    @PutMapping("/{id}")
    public Production updateProduction(@PathVariable Long id,
                                       @RequestBody Production production){
        return service.updateProduction(id, production);
    }

    @DeleteMapping("/{id}")
    public String deleteProduction(@PathVariable Long id){
        service.deleteProduction(id);
        return "Production Deleted Successfully";
    }

}