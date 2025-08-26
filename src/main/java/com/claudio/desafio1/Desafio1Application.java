package com.claudio.desafio1;

import com.claudio.desafio1.entities.Order;
import com.claudio.desafio1.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Desafio1Application implements CommandLineRunner {

    @Autowired
    private OrderService orderService;

	public static void main(String[] args) {
		SpringApplication.run(Desafio1Application.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        var order = new Order(1034, 150.0, 20.0);
        var order1 = new Order(2282, 800.0, 10.0);
        var order2= new Order(1309, 95.90, 0.0);

        System.out.printf(String.format("%.2f\n", orderService.total(order)));
        System.out.printf(String.format("%.2f\n", orderService.total(order1)));
        System.out.printf(String.format("%.2f", orderService.total(order2)));

    }
}
