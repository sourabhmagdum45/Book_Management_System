package com.example.Spring_Boot_1_Bean.Demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class JspController {

	@RequestMapping("/newLife")
	public String newLifeDemo()
	{
		System.out.println("Yes Sourabh,Good One");
		return "NewFile";
	}
	
	@RequestMapping("/starts")
	public String StartsNewLife()
	{
		System.out.println("Stat the fresh life without any Guilt");
		return "Start";
	}
	
	
}
