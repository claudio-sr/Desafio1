package com.claudio.desafio1.services;

import com.claudio.desafio1.entities.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    @Autowired
    private ShippingService shippingService;

    public double total(Order order) {
        var percent =  order.getDiscount() / 100 * order.getBasic();
        return shippingService.shipment(order) - percent;
    }
}
