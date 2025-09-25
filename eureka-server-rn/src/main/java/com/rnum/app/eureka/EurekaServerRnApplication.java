package com.rnum.app.eureka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@EnableEurekaServer
@SpringBootApplication
public class EurekaServerRnApplication {

	public static void main(String[] args) {
		SpringApplication.run(EurekaServerRnApplication.class, args);
	}

}
