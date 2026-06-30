package com.chougule.agroexport.service;

import java.util.List;
import com.chougule.agroexport.entity.Shipment;

public interface ShipmentService {

    List<Shipment> getAllShipments();

    Shipment getShipmentById(Long id);

    Shipment saveShipment(Shipment shipment);

    Shipment updateShipment(Long id, Shipment shipment);

    void deleteShipment(Long id);
}