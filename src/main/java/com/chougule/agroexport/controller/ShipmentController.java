package com.chougule.agroexport.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.chougule.agroexport.entity.Shipment;
import com.chougule.agroexport.service.ShipmentService;

@RestController
@RequestMapping("/shipments")
@CrossOrigin("*")
public class ShipmentController {

    @Autowired
    private ShipmentService service;

    @GetMapping
    public List<Shipment> getAllShipments() {
        return service.getAllShipments();
    }

    @GetMapping("/{id}")
    public Shipment getShipmentById(@PathVariable Long id) {
        return service.getShipmentById(id);
    }

    @PostMapping
    public Shipment saveShipment(@RequestBody Shipment shipment) {
        return service.saveShipment(shipment);
    }

    @PutMapping("/{id}")
    public Shipment updateShipment(@PathVariable Long id,
                                   @RequestBody Shipment shipment) {
        return service.updateShipment(id, shipment);
    }

    @DeleteMapping("/{id}")
    public String deleteShipment(@PathVariable Long id) {
        service.deleteShipment(id);
        return "Shipment Deleted Successfully";
    }
}