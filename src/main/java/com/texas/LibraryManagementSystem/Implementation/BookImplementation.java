package com.texas.LibraryManagementSystem.Implementation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.texas.LibraryManagementSystem.Model.Book;
import com.texas.LibraryManagementSystem.Service.BookService;
import com.texas.LibraryManagementSystem.repositiory.BookRepository;

@Service
public class BookImplementation implements BookService {
	@Autowired
	private BookRepository bookRepo;

	@Override
	public Book addBook(Book bok) {
		return bookRepo.save(bok);
	}

	@Override
	public void deleteBook(int id) {
		bookRepo.deleteById(id);
	}

	@Override
	public void updateBook(Book bok) {
		bookRepo.save(bok);
	}

	@Override
	public Book getBookById(int id) {
		return bookRepo.findById(id).get();
	}

	@Override
	public List<Book> getAllBook() {
		return bookRepo.findAll();
	}

	@Override
	public List<Book> getByKeyword(String keyword) {
		return bookRepo.findByKeyword(keyword);
	}

	@Override
	public Page<Book> findPaginated(int pageNumber, int pageSize) {
		Pageable pageable = PageRequest.of(pageNumber - 1, pageSize);
		return this.bookRepo.findAll(pageable);
	}

	@Override
	public boolean existsByTitle(String book_title) {
		return bookRepo.findByTitle(book_title) != null;
	}

}
