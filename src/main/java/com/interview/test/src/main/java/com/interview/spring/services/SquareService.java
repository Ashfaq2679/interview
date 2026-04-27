package com.interview.spring.services;

import org.springframework.stereotype.Service;

@Service("squareService")
public class SquareService extends ShapeService {
	
	public SquareService() {
		System.out.println("SquareService constructor called");
	}
	
	public double calculateArea(double radius) {
		return radius * radius;
	}
	
	@Override
	public String toString() {
		return "SquareService";
	}
}
