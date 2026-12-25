package com.example.Spring_Boot_1_Bean.Demo;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

	@RequestMapping("demoData")
	public String Demo_details()
	{
		System.out.println("Hello Sourabh");
		return "comeback with Strong mindest that is best revenge";
	}
}
