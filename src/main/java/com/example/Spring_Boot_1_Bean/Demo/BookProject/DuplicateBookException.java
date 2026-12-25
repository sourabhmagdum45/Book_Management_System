package com.example.Spring_Boot_1_Bean.Demo.BookProject;

public class DuplicateBookException extends RuntimeException{
	
	public DuplicateBookException(String message)
	{
		super(message);
	}

}
