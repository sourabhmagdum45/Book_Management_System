package com.example.Spring_Boot_1_Bean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

//Testing git diff command
@RequestMapping("/beans")
@RestController
public class MyController {

	@Autowired
	private MyService myService;
	
	
	@GetMapping("/hello")
    public String sayHello() {
        return myService.serve();
    }
}
