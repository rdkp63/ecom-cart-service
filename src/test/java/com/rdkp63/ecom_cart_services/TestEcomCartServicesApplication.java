package com.rdkp63.ecom_cart_services;

import org.springframework.boot.SpringApplication;

public class TestEcomCartServicesApplication {

	public static void main(String[] args) {
		SpringApplication.from(EcomCartServicesApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
