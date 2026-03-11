package com.klef.fsad.exam.controller;

import com.klef.fsad.exam.model.SupplierOrder;
import com.klef.fsad.exam.service.SupplierOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/supplierorders")
public class SupplierOrderController {

    @Autowired
    private SupplierOrderService supplierOrderService;

    /**
     * POST - Add a new SupplierOrder
     * URL: POST http://localhost:8080/api/supplierorders/add
     */
    @PostMapping("/add")
    public ResponseEntity<?> addSupplierOrder(@RequestBody SupplierOrder supplierOrder) {
        try {
            SupplierOrder savedOrder = supplierOrderService.addSupplierOrder(supplierOrder);
            return new ResponseEntity<>(savedOrder, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            return new ResponseEntity<>("Error adding SupplierOrder: " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * GET - Retrieve all SupplierOrders
     * URL: GET http://localhost:8080/api/supplierorders/all
     */
    @GetMapping("/all")
    public ResponseEntity<?> getAllSupplierOrders() {
        try {
            List<SupplierOrder> orders = supplierOrderService.getAllSupplierOrders();
            if (orders.isEmpty()) {
                return new ResponseEntity<>("No supplier orders found.", HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<>(orders, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Error fetching SupplierOrders: " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * GET - Retrieve a SupplierOrder by ID
     * URL: GET http://localhost:8080/api/supplierorders/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getSupplierOrderById(@PathVariable Long id) {
        try {
            Optional<SupplierOrder> order = supplierOrderService.getSupplierOrderById(id);
            if (order.isPresent()) {
                return new ResponseEntity<>(order.get(), HttpStatus.OK);
            } else {
                return new ResponseEntity<>("SupplierOrder not found with ID: " + id, HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return new ResponseEntity<>("Error fetching SupplierOrder: " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * GET - Retrieve SupplierOrders by Status
     * URL: GET http://localhost:8080/api/supplierorders/status/{status}
     */
    @GetMapping("/status/{status}")
    public ResponseEntity<?> getSupplierOrdersByStatus(@PathVariable String status) {
        try {
            List<SupplierOrder> orders = supplierOrderService.getSupplierOrdersByStatus(status);
            if (orders.isEmpty()) {
                return new ResponseEntity<>("No orders found with status: " + status, HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<>(orders, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Error fetching orders by status: " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}
