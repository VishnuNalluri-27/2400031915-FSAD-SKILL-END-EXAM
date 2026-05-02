package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Shipment;
import com.klef.fsad.exam.repository.ShipmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ShipmentService {

    @Autowired
    private ShipmentRepository shipmentRepository;

    public Shipment addShipment(Shipment shipment) {
        if (shipment.getShipmentId() == null) {
            throw new IllegalArgumentException("Shipment ID must not be null");
        }
        if (shipmentRepository.existsById(shipment.getShipmentId())) {
            throw new IllegalArgumentException("Shipment with this ID already exists");
        }
        return shipmentRepository.save(shipment);
    }

    public Shipment updateShipment(Long id, Shipment shipmentDetails) {
        Optional<Shipment> optionalShipment = shipmentRepository.findById(id);
        if (optionalShipment.isPresent()) {
            Shipment existingShipment = optionalShipment.get();
            // Update fields
            if (shipmentDetails.getName() != null) {
                existingShipment.setName(shipmentDetails.getName());
            }
            if (shipmentDetails.getDate() != null) {
                existingShipment.setDate(shipmentDetails.getDate());
            }
            if (shipmentDetails.getStatus() != null) {
                existingShipment.setStatus(shipmentDetails.getStatus());
            }
            return shipmentRepository.save(existingShipment);
        } else {
            throw new IllegalArgumentException("Shipment not found with id " + id);
        }
    }
}
