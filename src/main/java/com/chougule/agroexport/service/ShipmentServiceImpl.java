package com.chougule.agroexport.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chougule.agroexport.entity.Shipment;
import com.chougule.agroexport.repository.ShipmentRepository;

@Service
public class ShipmentServiceImpl implements ShipmentService {

    @Autowired
    private ShipmentRepository repository;

    @Override
    public List<Shipment> getAllShipments() {
        return repository.findAll();
    }

    @Override
    public Shipment getShipmentById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Shipment saveShipment(Shipment shipment) {
        return repository.save(shipment);
    }

    @Override
    public Shipment updateShipment(Long id, Shipment shipment) {

        Shipment existing = repository.findById(id).orElse(null);

        if (existing != null) {

            existing.setShipmentNumber(shipment.getShipmentNumber());
            existing.setOrderNumber(shipment.getOrderNumber());
            existing.setDestinationCountry(shipment.getDestinationCountry());
            existing.setPortName(shipment.getPortName());
            existing.setShipmentDate(shipment.getShipmentDate());
            existing.setStatus(shipment.getStatus());

            return repository.save(existing);
        }

        return null;
    }

    @Override
    public void deleteShipment(Long id) {
        repository.deleteById(id);
    }
}