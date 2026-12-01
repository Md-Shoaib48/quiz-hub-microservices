package com.msa.quizhub.service.registry;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@EnableEurekaServer
@SpringBootApplication
public class QuizHubServiceRegistryApplication {

	public static void main(String[] args) {
		SpringApplication.run(QuizHubServiceRegistryApplication.class, args);
	}

}
