package com.mrp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mrp.entity.Inventory;
import com.mrp.repository.InventoryRepository;

@Service
public class InventoryServiceImpl implements InventoryService {

    @Autowired
    private InventoryRepository repository;

    @Override
    public Inventory saveInventory(Inventory inventory) {
        return repository.save(inventory);
    }

    @Override
    public List<Inventory> getAllInventory() {
        return repository.findAll();
    }

    @Override
    public Inventory getInventoryById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Inventory Not Found"));
    }

    @Override
    public Inventory updateInventory(Long id, Inventory inventory) {

        Inventory existing = getInventoryById(id);

        existing.setMaterialName(inventory.getMaterialName());
        existing.setCurrentStock(inventory.getCurrentStock());
        existing.setMinimumStock(inventory.getMinimumStock());
        existing.setMaximumStock(inventory.getMaximumStock());
        existing.setWarehouse(inventory.getWarehouse());

        return repository.save(existing);
    }

    @Override
    public void deleteInventory(Long id) {

        Inventory inventory = getInventoryById(id);

        repository.delete(inventory);
    }

}