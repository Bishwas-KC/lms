package com.texas.LibraryManagementSystem.repositiory;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.texas.LibraryManagementSystem.Model.Book;
import com.texas.LibraryManagementSystem.Model.Issue;

@Repository
public interface IssueRepository extends JpaRepository<Issue, Integer> {

	List<Issue> findAllByBookStatus(String bookStatus);

	Issue findByBook(Book book);

	// sending email to fined member
	List<Issue> findByMemberEmail(String email);

	// find the member whose book status is
	@Query("SELECT COUNT(i) FROM Issue i WHERE i.bookStatus = :status")
	long countByBookStatus(@Param("status") String status);

	@Query("SELECT i FROM Issue i WHERE i.member.id = :id AND i.book.book_id = :book_id")
	List<Issue> findIssuesByIdAndBookId(@Param("id") long id, @Param("book_id") int bookId);

	@Query("SELECT COUNT(p) FROM Issue p WHERE p.member.id = :id")
	long countByMemberid(@Param("id") Long id);


}
