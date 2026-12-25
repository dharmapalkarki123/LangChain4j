package com.langchain4j.repositories;

import com.langchain4j.model.ShipmentTracking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ShipmentTrackingRepository   extends JpaRepository<ShipmentTracking, Long> {

    Optional<ShipmentTracking> findByOrderId(String orderId);
}
