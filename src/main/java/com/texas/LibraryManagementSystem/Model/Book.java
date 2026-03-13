package com.texas.LibraryManagementSystem.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Book")
public class Book {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int book_id;
	private String book_title;
	private String book_author;
	private long book_price;
	private int book_copies;

	public Book() {

	}

	public Book(int book_id, String book_title, String book_author, long book_price, int book_copies) {
		super();
		this.book_id = book_id;
		this.book_title = book_title;
		this.book_author = book_author;
		this.book_price = book_price;
		this.book_copies = book_copies;

	}

	public int getBook_id() {
		return book_id;
	}

	public void setBook_id(int book_id) {
		this.book_id = book_id;
	}

	public String getBook_title() {
		return book_title;
	}

	public void setBook_title(String book_title) {
		this.book_title = book_title;
	}

	public String getBook_author() {
		return book_author;
	}

	public void setBook_author(String book_author) {
		this.book_author = book_author;
	}

	public long getBook_price() {
		return book_price;
	}

	public void setBook_price(long book_price) {
		this.book_price = book_price;
	}

	public int getBook_copies() {
		return book_copies;
	}

	public void setBook_copies(int book_copies) {
		this.book_copies = book_copies;
	}

}
