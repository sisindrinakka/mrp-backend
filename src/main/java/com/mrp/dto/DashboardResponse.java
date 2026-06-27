package com.mrp.dto;

public class DashboardResponse {

    private long materialCount;
    private long supplierCount;
    private long inventoryCount;
    private long purchaseOrderCount;
    private long productionCount;
    private long lowStockCount;

    public DashboardResponse() {
    }

    public DashboardResponse(long materialCount,
                             long supplierCount,
                             long inventoryCount,
                             long purchaseOrderCount,
                             long productionCount,
                             long lowStockCount) {

        this.materialCount = materialCount;
        this.supplierCount = supplierCount;
        this.inventoryCount = inventoryCount;
        this.purchaseOrderCount = purchaseOrderCount;
        this.productionCount = productionCount;
        this.lowStockCount = lowStockCount;
    }

    public long getMaterialCount() {
        return materialCount;
    }

    public void setMaterialCount(long materialCount) {
        this.materialCount = materialCount;
    }

    public long getSupplierCount() {
        return supplierCount;
    }

    public void setSupplierCount(long supplierCount) {
        this.supplierCount = supplierCount;
    }

    public long getInventoryCount() {
        return inventoryCount;
    }

    public void setInventoryCount(long inventoryCount) {
        this.inventoryCount = inventoryCount;
    }

    public long getPurchaseOrderCount() {
        return purchaseOrderCount;
    }

    public void setPurchaseOrderCount(long purchaseOrderCount) {
        this.purchaseOrderCount = purchaseOrderCount;
    }

    public long getProductionCount() {
        return productionCount;
    }

    public void setProductionCount(long productionCount) {
        this.productionCount = productionCount;
    }

    public long getLowStockCount() {
        return lowStockCount;
    }

    public void setLowStockCount(long lowStockCount) {
        this.lowStockCount = lowStockCount;
    }
}