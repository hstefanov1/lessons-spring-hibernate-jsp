package com.findmore.car.dealership;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@EnableAutoConfiguration
@ComponentScan(basePackages = { "com.findmore.car.dealership.*" })
public class CarNextApplication {

	public static void main(String[] args) {
		SpringApplication.run(CarNextApplication.class, args);
	}

}
