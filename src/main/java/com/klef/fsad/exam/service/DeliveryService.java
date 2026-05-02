package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Delivery;
import java.util.List;

public interface DeliveryService {
    Delivery addDelivery(Delivery delivery);

    List<Delivery> getAllDeliveries();

    Delivery getDeliveryById(Integer deliveryId);

    void deleteDelivery(Integer deliveryId);
}
