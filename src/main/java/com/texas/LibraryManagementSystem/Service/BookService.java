package com.texas.LibraryManagementSystem.Service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import com.texas.LibraryManagementSystem.Model.Book;

@Service
public interface BookService {

	public Book addBook(Book bok);

	public List<Book> getByKeyword(String keyword);

	boolean existsByTitle(String book_title);

	void deleteBook(int id);

	void updateBook(Book bok);

	Book getBookById(int id);

	List<Book> getAllBook();

	Page<Book> findPaginated(int pageNumber, int pageSize);

}
