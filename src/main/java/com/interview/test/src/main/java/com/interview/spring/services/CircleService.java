package com.interview.spring.services;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service("circleService")
@Primary
public class CircleService extends ShapeService {
	
	public CircleService() {
		System.out.println("CircleService constructor called");
	}
	
	public double calculateArea(double radius) {
		return Math.PI * Math.pow(radius, 2);
	}
	
	@Override
	public String toString() {
		return "CircleService";
	}
}
