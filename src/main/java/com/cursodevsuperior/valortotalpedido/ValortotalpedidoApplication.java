package com.cursodevsuperior.valortotalpedido;

import com.cursodevsuperior.valortotalpedido.entities.Order;
import com.cursodevsuperior.valortotalpedido.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan({"com.cursodevsuperior.valortotalpedido"})
public class ValortotalpedidoApplication implements CommandLineRunner {

	@Autowired
	OrderService orderService;

	public static void main(String[] args) {
		SpringApplication.run(ValortotalpedidoApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		Order exemplo1 = new Order(1034, 150.00, 20.0);
		System.out.println("Pedido código: " + exemplo1.getCode());
		System.out.println("Valor total: " + orderService.total(exemplo1));
		System.out.println("--------------------------------------------");

		Order exemplo2 = new Order(2282, 800.00, 10.0);
		System.out.println("Pedido código: " + exemplo2.getCode());
		System.out.println("Valor total: " + orderService.total(exemplo2));
		System.out.println("--------------------------------------------");

		Order exemplo3 = new Order(1309, 95.90, 0.0);
		System.out.println("Pedido código: " + exemplo3.getCode());
		System.out.println("Valor total: " + orderService.total(exemplo3));
	}
}