package com.example.Spring_Boot_1_Bean.Demo.BookProject;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface BookRepository extends JpaRepository<Book, Integer> {

	  @Query("SELECT b FROM Book b WHERE b.bauthor = :bauthor")
	    List<Book> findBooksByAuthor(@Param("bauthor") String bauthor);
	  
	  @Query("SELECT b FROM Book b WHERE b.quantity > :qty")
	  List<Book> findBooksByQuantity(@Param("qty") int qty);
	  
	  
//	  native Query use table name not entity name(class name)
	  @Query(
			    value = "SELECT * FROM book_details WHERE quantity > :qty",
			    nativeQuery = true
			)
			List<Book> findBooksByQuantityNative(@Param("qty") int qty);
	  
	  
	  boolean existsByBnameAndBauthor(String bname,String bauthor);
}
