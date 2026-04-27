package com.interview.test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.interview.spring.services.ShapeService;

@SpringBootApplication(scanBasePackages={"com.interview.test", "com.interview.spring"})
public class TestApplication implements CommandLineRunner {
	
	public static void main(String[] args) {
		SpringApplication.run(TestApplication.class, args);
	}

	@Autowired
	private ShapeService shapeService;

	@Override
	public void run(String... args) throws Exception {
		shapeService.getShapes(shapeService, shapeService);
	}

}
