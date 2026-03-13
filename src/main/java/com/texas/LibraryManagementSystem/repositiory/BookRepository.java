package com.texas.LibraryManagementSystem.repositiory;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.texas.LibraryManagementSystem.Model.Book;

@Repository
public interface BookRepository extends JpaRepository<Book, Integer> {

	// public boolean existsBybook_title(String book_title);
	@Query("SELECT b FROM Book b WHERE b.book_title = :book_title")
    Book findByTitle(@Param("book_title") String book_title);
	

	@Query(value = "select * from Book b where b.book_title like %:keyword% or b.book_author like %:keyword%", nativeQuery = true)
	List<Book> findByKeyword(String keyword);

	// List<Shop> findByKeyword(@Param("keyword") String keyword);
	@Query("SELECT COUNT(b) FROM Book b")
	long countBooks();

	default int countBooksAsInt() {
		return (int) countBooks();
	}
}
