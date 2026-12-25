package com.example.Spring_Boot_1_Bean.Dependency_Injection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.Spring_Boot_1_Bean.annotaion.Engine;

@Component
public class BikeFieldInjectionType {

	@Autowired
	private Engine engine;
	
	public String getBikeInfo()
	{
		return "Bike has"+engine.type();
	}
}
