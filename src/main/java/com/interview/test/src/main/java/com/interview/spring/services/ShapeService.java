package com.interview.spring.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class ShapeService {
	
	public List<ShapeService> getShapes(@Autowired ShapeService circleService, @Autowired ShapeService squareService) {
		List<ShapeService> list = List.of(circleService, squareService);
		System.out.println("AppConfig.getShapeService called with: " + circleService.getClass().getSimpleName() + ", " + squareService.getClass().getSimpleName());
		return list;
	}
	
	public String getShapeType(int numberOfSides) {
		switch (numberOfSides) {
			case 3:
				return "Triangle";
			case 4:
				return "Quadrilateral";
			case 5:
				return "Pentagon";
			case 6:
				return "Hexagon";
			default:
				return "Unknown Shape";
		}
	}
}
