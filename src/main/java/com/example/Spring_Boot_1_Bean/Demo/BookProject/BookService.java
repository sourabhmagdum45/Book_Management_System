package com.example.Spring_Boot_1_Bean.Demo.BookProject;
import java.util.*;

import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;



@Service
public class BookService {

	@Autowired
	private BookRepository repo;
	
	private static final Logger log=org.slf4j.LoggerFactory.getLogger(BookService.class);
	
	
	//list
	public List<Book>  getAllBook()
	{
		return repo.findAll();
	}
	
	public Book saveBooks(Book book)
	{
		boolean exist=repo.existsByBnameAndBauthor(book.getBname(),book.getBauthor());
		log.info("Book Details :{}",exist);
		if(exist)
		{
			throw new DuplicateBookException("This book already exists");
		}
			Book booksNotify=repo.save(book);	
		return booksNotify;
	}
	
	public void deleteBook(int bid)
	{
		 log.info("Delete request received for Book ID: {}", bid);

	Book book=repo.findById(bid)
			.orElseThrow(()->new BookNotFoundException("Book with ID "+bid+" not Found"));
	
	
	repo.delete(book);
	log.info("Book deleted successfully. Book ID: {}", bid);
	}
	
	public Book updateBook(int bid)
	{
		return repo.findById(bid).get();
	}
	
	public List<Book> getBooksByAuthor(String bauthor) {

	    return repo.findBooksByAuthor(bauthor);
	}
	
	public List<Book> getBooksByQuantity(int qty) {
	    return repo.findBooksByQuantity(qty);
	}
	
	
	
}
