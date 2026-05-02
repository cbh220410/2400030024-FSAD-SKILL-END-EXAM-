package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Delivery;
import com.klef.fsad.exam.repository.DeliveryRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class DeliveryServiceImpl implements DeliveryService {

    private final DeliveryRepository deliveryRepository;

    public DeliveryServiceImpl(DeliveryRepository deliveryRepository) {
        this.deliveryRepository = deliveryRepository;
    }

    @Override
    public Delivery addDelivery(Delivery delivery) {
        if (deliveryRepository.existsById(delivery.getDeliveryId())) {
            throw new IllegalArgumentException("Delivery ID already exists: " + delivery.getDeliveryId());
        }
        return deliveryRepository.save(delivery);
    }

    @Override
    public List<Delivery> getAllDeliveries() {
        return deliveryRepository.findAll();
    }

    @Override
    public Delivery getDeliveryById(Integer deliveryId) {
        return deliveryRepository.findById(deliveryId)
                .orElseThrow(() -> new IllegalArgumentException("Delivery ID not found: " + deliveryId));
    }

    @Override
    public void deleteDelivery(Integer deliveryId) {
        if (!deliveryRepository.existsById(deliveryId)) {
            throw new IllegalArgumentException("Delivery ID not found: " + deliveryId);
        }
        deliveryRepository.deleteById(deliveryId);
    }
}
