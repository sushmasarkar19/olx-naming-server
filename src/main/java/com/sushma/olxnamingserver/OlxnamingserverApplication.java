package com.sushma.olxnamingserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class OlxnamingserverApplication {

	public static void main(String[] args) {
		SpringApplication.run(OlxnamingserverApplication.class, args);
	}

}
