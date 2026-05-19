package com.inventory.util;

public class DashboardResponse {

    private Long totalProducts;
    private int expiredProducts;
    private int lowStockProducts;

    public Long getTotalProducts() {
        return totalProducts;
    }

    public void setTotalProducts(Long totalProducts) {
        this.totalProducts = totalProducts;
    }

    public int getExpiredProducts() {
        return expiredProducts;
    }

    public void setExpiredProducts(int expiredProducts) {
        this.expiredProducts = expiredProducts;
    }

    public int getLowStockProducts() {
        return lowStockProducts;
    }

    public void setLowStockProducts(int lowStockProducts) {
        this.lowStockProducts = lowStockProducts;
    }
}