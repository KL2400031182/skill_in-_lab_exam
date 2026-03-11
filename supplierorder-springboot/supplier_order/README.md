# SupplierOrder Spring Boot Application

## Package Structure
```
com.klef.fsad.exam
├── ExamApplication.java          (Main class)
├── model/
│   └── SupplierOrder.java        (Entity)
├── repository/
│   └── SupplierOrderRepository.java  (JPA Repository)
├── service/
│   └── SupplierOrderService.java     (Business Logic)
└── controller/
    └── SupplierOrderController.java  (REST Endpoints)
```

## Database Setup
- Database name: `fsadexam`
- Update `src/main/resources/application.properties` with your MySQL credentials.

## Running the Application
```bash
mvn spring-boot:run
```

---

## Postman API Testing

### 1. POST - Add SupplierOrder
- **Method:** POST  
- **URL:** `http://localhost:8080/api/supplierorders/add`  
- **Headers:** `Content-Type: application/json`  
- **Body (raw JSON):**
```json
{
    "supplierOrderId": 1001,
    "name": "Office Supplies Order",
    "date": "2024-03-11",
    "status": "Pending",
    "supplierName": "ABC Suppliers",
    "quantity": 50,
    "totalAmount": 2500.00,
    "description": "Monthly office supplies"
}
```

---

### 2. GET - Retrieve All SupplierOrders
- **Method:** GET  
- **URL:** `http://localhost:8080/api/supplierorders/all`

---

### 3. GET - Retrieve SupplierOrder by ID
- **Method:** GET  
- **URL:** `http://localhost:8080/api/supplierorders/1001`

---

### 4. GET - Retrieve SupplierOrders by Status
- **Method:** GET  
- **URL:** `http://localhost:8080/api/supplierorders/status/Pending`

---

## Notes
- `supplierOrderId` MUST be provided manually in the request body and cannot be null.
- The ID is NOT auto-generated; it must always be supplied by the client.
