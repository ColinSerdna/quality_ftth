package com.rnum.app.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@EnableDiscoveryClient
@SpringBootApplication
public class SpringCloudGatewayRnApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringCloudGatewayRnApplication.class, args);
	}

}