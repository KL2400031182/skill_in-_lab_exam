package com.klef.fsad.exam.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Entity
@Table(name = "supplier_orders")
public class SupplierOrder {

    @Id
    @Column(name = "supplier_order_id", nullable = false)
    private Long supplierOrderId;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "date", nullable = false)
    private LocalDate date;

    @Column(name = "status", nullable = false, length = 50)
    private String status;

    @Column(name = "supplier_name", length = 100)
    private String supplierName;

    @Column(name = "quantity")
    private Integer quantity;

    @Column(name = "total_amount")
    private Double totalAmount;

    @Column(name = "description", length = 255)
    private String description;

    // Default constructor
    public SupplierOrder() {}

    // Parameterized constructor
    public SupplierOrder(Long supplierOrderId, String name, LocalDate date, String status,
                         String supplierName, Integer quantity, Double totalAmount, String description) {
        this.supplierOrderId = supplierOrderId;
        this.name = name;
        this.date = date;
        this.status = status;
        this.supplierName = supplierName;
        this.quantity = quantity;
        this.totalAmount = totalAmount;
        this.description = description;
    }

    // Getters and Setters
    public Long getSupplierOrderId() {
        return supplierOrderId;
    }

    public void setSupplierOrderId(Long supplierOrderId) {
        this.supplierOrderId = supplierOrderId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "SupplierOrder{" +
                "supplierOrderId=" + supplierOrderId +
                ", name='" + name + '\'' +
                ", date=" + date +
                ", status='" + status + '\'' +
                ", supplierName='" + supplierName + '\'' +
                ", quantity=" + quantity +
                ", totalAmount=" + totalAmount +
                ", description='" + description + '\'' +
                '}';
    }
}
