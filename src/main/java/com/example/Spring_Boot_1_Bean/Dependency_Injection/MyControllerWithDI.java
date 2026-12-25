package com.example.Spring_Boot_1_Bean.Dependency_Injection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Spring_Boot_1_Bean.annotaion.Car;
import com.example.Spring_Boot_1_Bean.annotaion.Engine;

@RestController
public class MyControllerWithDI {

	@Autowired
	private Engine engine;
	
	@Autowired
	private Car car;
	
	@Autowired
	private BikeFieldInjectionType bike;
	
	@Autowired
	private TruckSetterType truck;
	
	
	@GetMapping("/vehicles")
	public String getVehiclesInfo()
	{
		return car.getCarInfo()+ " | " +truck.getTruckInfo()+ " | " +bike.getBikeInfo();
	}
}
