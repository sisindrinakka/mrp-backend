package com.mrp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.mrp.dto.DashboardResponse;
import com.mrp.repository.InventoryRepository;
import com.mrp.repository.MaterialRepository;
import com.mrp.repository.ProductionRepository;
import com.mrp.repository.PurchaseOrderRepository;
import com.mrp.repository.SupplierRepository;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "http://localhost:5173")
public class DashboardController {

    @Autowired
    private MaterialRepository materialRepository;

    @Autowired
    private SupplierRepository supplierRepository;

    @Autowired
    private InventoryRepository inventoryRepository;

    @Autowired
    private PurchaseOrderRepository purchaseOrderRepository;

    @Autowired
    private ProductionRepository productionRepository;

    @GetMapping
    public DashboardResponse getDashboard() {

        DashboardResponse response = new DashboardResponse();

        response.setMaterialCount(materialRepository.count());
        response.setSupplierCount(supplierRepository.count());
        response.setInventoryCount(inventoryRepository.count());
        response.setPurchaseOrderCount(purchaseOrderRepository.count());
        response.setProductionCount(productionRepository.count());

        long lowStock = inventoryRepository.findAll()
                .stream()
                .filter(i -> i.getCurrentStock() <= i.getMinimumStock())
                .count();

        response.setLowStockCount(lowStock);

        return response;
    }

}