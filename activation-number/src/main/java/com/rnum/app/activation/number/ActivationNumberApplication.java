package com.rnum.app.activation.number;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@EnableDiscoveryClient
@SpringBootApplication
public class ActivationNumberApplication {

	public static void main(String[] args) {
		SpringApplication.run(ActivationNumberApplication.class, args);
	}

}
