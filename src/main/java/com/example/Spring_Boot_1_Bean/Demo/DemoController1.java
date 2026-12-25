package com.example.Spring_Boot_1_Bean.Demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class DemoController1 {

	@RequestMapping("demoDat")
	public String Demo_details()
	{
		System.out.println("Hello Sourabh");
		return "new.html";
	}
	
}
