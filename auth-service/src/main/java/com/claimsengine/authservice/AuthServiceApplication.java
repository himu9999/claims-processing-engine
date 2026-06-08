package com.claimsengine.authservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.TimeZone;

@SpringBootApplication
public class AuthServiceApplication {

	public static void main(String[] args) {
		// Fix: Force the JVM to use the modern standard timezone name BEFORE initializing Spring/Database
		TimeZone.setDefault(TimeZone.getTimeZone("Asia/Kolkata"));

		SpringApplication.run(AuthServiceApplication.class, args);
	}
}