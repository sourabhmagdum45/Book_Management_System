package com.example.Spring_Boot_1_Bean.Dependency_Injection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.Spring_Boot_1_Bean.annotaion.Engine;

@Component
public class TruckSetterType {

	
	private Engine engine;
	
	@Autowired
	public void setType(Engine engine)
	{
		this.engine=engine;
	}
	
	public String getTruckInfo()
	{
		return "Truck has"+engine.type();
	}
}
