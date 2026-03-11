package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.SupplierOrder;
import com.klef.fsad.exam.repository.SupplierOrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SupplierOrderService {

    @Autowired
    private SupplierOrderRepository supplierOrderRepository;

    // Add a new SupplierOrder (POST)
    public SupplierOrder addSupplierOrder(SupplierOrder supplierOrder) {
        // Validate that supplierOrderId is provided
        if (supplierOrder.getSupplierOrderId() == null) {
            throw new IllegalArgumentException("SupplierOrder ID must be provided and cannot be null.");
        }
        return supplierOrderRepository.save(supplierOrder);
    }

    // Get all SupplierOrders (GET)
    public List<SupplierOrder> getAllSupplierOrders() {
        return supplierOrderRepository.findAll();
    }

    // Get a SupplierOrder by ID (GET)
    public Optional<SupplierOrder> getSupplierOrderById(Long id) {
        return supplierOrderRepository.findById(id);
    }

    // Get SupplierOrders by Status
    public List<SupplierOrder> getSupplierOrdersByStatus(String status) {
        return supplierOrderRepository.findByStatus(status);
    }

}
