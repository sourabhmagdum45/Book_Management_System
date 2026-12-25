package com.example.Spring_Boot_1_Bean.annotaion;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Car {

	private Engine engine;
	
	 public Car(Engine engine)
	{
		this.engine=engine;
	}
	 
	 public String getCarInfo()
	 {
		 return "Car has"+engine.type();
	 }
}
