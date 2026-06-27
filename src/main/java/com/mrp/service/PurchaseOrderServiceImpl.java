package com.mrp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mrp.entity.PurchaseOrder;
import com.mrp.repository.PurchaseOrderRepository;

@Service
public class PurchaseOrderServiceImpl implements PurchaseOrderService {

    @Autowired
    private PurchaseOrderRepository repository;

    @Override
    public PurchaseOrder savePurchaseOrder(PurchaseOrder purchaseOrder) {
        return repository.save(purchaseOrder);
    }

    @Override
    public List<PurchaseOrder> getAllPurchaseOrders() {
        return repository.findAll();
    }

    @Override
    public PurchaseOrder getPurchaseOrderById(Long id) {

        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Purchase Order Not Found"));

    }

    @Override
    public PurchaseOrder updatePurchaseOrder(Long id, PurchaseOrder purchaseOrder) {

        PurchaseOrder existing = getPurchaseOrderById(id);

        existing.setPoNumber(purchaseOrder.getPoNumber());
        existing.setSupplierName(purchaseOrder.getSupplierName());
        existing.setMaterialName(purchaseOrder.getMaterialName());
        existing.setQuantity(purchaseOrder.getQuantity());
        existing.setUnitPrice(purchaseOrder.getUnitPrice());
        existing.setOrderDate(purchaseOrder.getOrderDate());
        existing.setStatus(purchaseOrder.getStatus());

        return repository.save(existing);
    }

    @Override
    public void deletePurchaseOrder(Long id) {

        PurchaseOrder purchaseOrder = getPurchaseOrderById(id);

        repository.delete(purchaseOrder);
    }

}