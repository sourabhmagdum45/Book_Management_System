package com.example.Spring_Boot_1_Bean;

import org.springframework.stereotype.Component;

@Component
public class MyService {

	public String serve()
	{
		return "Hello, I am a Spring Bean!";
	}
}
