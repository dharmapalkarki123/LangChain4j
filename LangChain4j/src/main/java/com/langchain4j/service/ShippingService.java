package com.langchain4j.service;

import com.langchain4j.model.ShipmentTracking;
import com.langchain4j.repositories.ShipmentTrackingRepository;
import org.springframework.stereotype.Service;

@Service
public class ShippingService {

    private ShipmentTrackingRepository shipmentTrackingRepository;

    public ShippingService(ShipmentTrackingRepository shipmentTrackingRepository){
        this.shipmentTrackingRepository = shipmentTrackingRepository;
    }

    public ShipmentTracking getTracking(String orderId) {
        return shipmentTrackingRepository.findByOrderId(orderId).
                orElseThrow(()->new RuntimeException("Shipment Not Found For This" +orderId));
    }



}
