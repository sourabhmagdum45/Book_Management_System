package com.example.Spring_Boot_1_Bean.Demo.BookProject;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Entity
@Table(name="Book_details")
public class Book {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int bno;
	
	@NotBlank(message="Book name is required")
	@Size(min=3,max=100,message="book name must in between 3 and 30 characters")
	private String bname;
	
	@NotBlank(message="Book Author is required")
	@Size(min=3,max=100, message = "Author name must be between 3 and 30 characters")
	private String bauthor;
	
	
	@Min(value = 1, message = "Quantity must be greater than 0")
	@Max(value=100,message="Quantity must be less than 100")
	private int quantity;
	
	public int getBno() {
		return bno;
	}
	public void setBno(int bno) {
		this.bno = bno;
	}
	public String getBname() {
		return bname;
	}
	public void setBname(String bname) {
		this.bname = bname;
	}
	public String getBauthor() {
		return bauthor;
	}
	public void setBauthor(String bauthor) {
		this.bauthor = bauthor;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public Book(int bno, String bname, String bauthor, int quantity) {
		super();
		this.bno = bno;
		this.bname = bname;
		this.bauthor = bauthor;
		this.quantity = quantity;
	}
	public Book() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "Book [bno=" + bno + ", bname=" + bname + ", bauthor=" + bauthor + ", quantity=" + quantity + "]";
	}
	
	

}
