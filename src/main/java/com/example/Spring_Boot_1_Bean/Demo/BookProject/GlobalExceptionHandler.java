package com.example.Spring_Boot_1_Bean.Demo.BookProject;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(BookNotFoundException.class)
	public String handleBookNotFound(BookNotFoundException ex,
	RedirectAttributes redirectAttributes){
		
		redirectAttributes.addFlashAttribute("errorMessage", ex.getMessage());
		
		return "redirect:/list";
		
	}
	
	@ExceptionHandler(DuplicateBookException.class)
	public String createBookNotFound(DuplicateBookException ex,RedirectAttributes redirectAttributes)
	{
		 redirectAttributes.addFlashAttribute(
		            "errorMessage",
		            "This book already exists1!"
		        );
		 return "redirect:/add-Book";
	}
}
