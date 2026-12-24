package com.example.pharmacyservice;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class PharmacyServiceApplication {

	@Value("${app.branch-name}")
	private String branchName;

	@Value("${app.hotline}")
	private String hotline;

	public static void main(String[] args) {
		SpringApplication.run(PharmacyServiceApplication.class, args);
	}

	@Bean
	public CommandLineRunner printBranchInfo() {
		return args -> {
			System.out.println("======================================");
			System.out.println("Chi nhanh: " + branchName);
			System.out.println("Hotline  : " + hotline);
			System.out.println("======================================");
		};
	}
}