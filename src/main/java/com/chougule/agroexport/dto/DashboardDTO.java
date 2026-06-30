package com.chougule.agroexport.dto;

public class DashboardDTO {

    private long totalProducts;
    private long totalCustomers;
    private long totalOrders;
    private long totalShipments;

    public DashboardDTO() {
    }

    public DashboardDTO(long totalProducts,
                        long totalCustomers,
                        long totalOrders,
                        long totalShipments) {

        this.totalProducts = totalProducts;
        this.totalCustomers = totalCustomers;
        this.totalOrders = totalOrders;
        this.totalShipments = totalShipments;
    }

    public long getTotalProducts() {
        return totalProducts;
    }

    public void setTotalProducts(long totalProducts) {
        this.totalProducts = totalProducts;
    }

    public long getTotalCustomers() {
        return totalCustomers;
    }

    public void setTotalCustomers(long totalCustomers) {
        this.totalCustomers = totalCustomers;
    }

    public long getTotalOrders() {
        return totalOrders;
    }

    public void setTotalOrders(long totalOrders) {
        this.totalOrders = totalOrders;
    }

    public long getTotalShipments() {
        return totalShipments;
    }

    public void setTotalShipments(long totalShipments) {
        this.totalShipments = totalShipments;
    }
}