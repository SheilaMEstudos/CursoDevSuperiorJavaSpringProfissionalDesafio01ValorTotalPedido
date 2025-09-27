package com.cursodevsuperior.valortotalpedido.services;

import com.cursodevsuperior.valortotalpedido.entities.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    @Autowired
    ShippingService shippingService;

    Double valorPorcentagemDesconto;

    public Double total (Order order) {

        this.valorPorcentagemDesconto = order.getBasic() * (order.getDiscount()/100);

        return order.getBasic() - this.valorPorcentagemDesconto + shippingService.shipment(order);
    }
}