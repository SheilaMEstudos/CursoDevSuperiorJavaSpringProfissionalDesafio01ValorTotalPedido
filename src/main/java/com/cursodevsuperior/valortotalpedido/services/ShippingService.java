package com.cursodevsuperior.valortotalpedido.services;

import com.cursodevsuperior.valortotalpedido.entities.Order;
import org.springframework.stereotype.Service;

@Service
public class ShippingService {

    public Double shipment (Order order) {

        if(order.getBasic() < 100.00){
            order.setDiscount(20.00);
        } else if (order.getBasic() >= 100.00 && order.getBasic() <= 200.00) {
            order.setDiscount(12.00);
        } else {
            order.setDiscount(0.00);
        }
        return order.getDiscount();
    }
}