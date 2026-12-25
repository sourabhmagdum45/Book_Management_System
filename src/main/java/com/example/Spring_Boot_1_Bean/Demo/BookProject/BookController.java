package com.example.Spring_Boot_1_Bean.Demo.BookProject;

import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.Spring_Boot_1_Bean.Demo.Employee;

@Controller
public class BookController {

	@Autowired
	private BookService service;
	
	@RequestMapping("/list")
	@PreAuthorize("permitAll()")
	public String listofBooks(Model model)
	{
		List<Book> bookList=service.getAllBook();
		model.addAttribute("bookList", bookList);
		return "Book-details";
	}
	
	@RequestMapping("/add-Book")
	   @PreAuthorize("hasAnyRole('USER','ADMIN')")
	public String AddBook(Model model)
	{
		Book books=new Book();
		model.addAttribute("books", books);
		return "Book-Add";
	}
	
	@PostMapping("/save-Book")
	   @PreAuthorize("hasAnyRole('USER','ADMIN')")
	public String saveBooks( @Valid @ModelAttribute("books") Book book,
	        BindingResult result,RedirectAttributes redirectAttributes) {

	    if (result.hasErrors()) {
	        return "Book-Add";
	    }
	    service.saveBooks(book);
	    redirectAttributes.addFlashAttribute(
	            "successMessage",
	            "Book inserted successfully!"
	        );
	    return "redirect:/list";
	}
	
//	@ExceptionHandler(DuplicateBookException.class)
//	public String createBookNotFound(DuplicateBookException ex,RedirectAttributes redirectAttributes)
//	{
//		 redirectAttributes.addFlashAttribute(
//		            "errorMessage",
//		            "This book already exists1!"
//		        );
//		 return "redirect:/add-Book";
//	}
	
	@RequestMapping("/deleteBook/{bid}")
	@PreAuthorize("hasRole('ADMIN')")
	public String deleteBook(
	        @PathVariable int bid,
	        RedirectAttributes redirectAttributes) {
	        service.deleteBook(bid);

	        redirectAttributes.addFlashAttribute(
	            "successMessage",
	            "Book deleted successfully!"
	        );
	    return "redirect:/list";
	}
	
//	@ExceptionHandler(BookNotFoundException.class)
//	public String handleBookNotFound(BookNotFoundException ex,
//	RedirectAttributes redirectAttributes){
//		
//		redirectAttributes.addFlashAttribute("errorMessage", ex.getMessage());
//		
//		return "redirect:/list";
//		
//	}//commented when we use globalExceptiohandler(means common code apply then that we use in gobalExceptionhandler.class)
	
	
	@RequestMapping("/searchBook/{bauthor}")
	@PreAuthorize("hasAnyRole('USER','ADMIN')")
	public String searchBooks(@PathVariable String bauthor, Model model) {

	    List<Book> bookList = service.getBooksByAuthor(bauthor);

	    model.addAttribute("bookList", bookList);

	    return "redirect:/list";
	}
	
	@GetMapping("/booksByQuantity")
	@PreAuthorize("permitAll()")
	public String booksByQuantity(Model model) {

	    List<Book> bookList = service.getBooksByQuantity(15);

	    model.addAttribute("bookList", bookList);

	    return "redirect:/list";
	}
	
	
}
