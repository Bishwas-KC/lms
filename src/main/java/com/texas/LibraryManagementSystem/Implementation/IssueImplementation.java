package com.texas.LibraryManagementSystem.Implementation;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.texas.LibraryManagementSystem.Model.Book;
import com.texas.LibraryManagementSystem.Model.Issue;
import com.texas.LibraryManagementSystem.Service.IssueService;
import com.texas.LibraryManagementSystem.repositiory.BookRepository;
import com.texas.LibraryManagementSystem.repositiory.IssueRepository;

@Service
public class IssueImplementation implements IssueService {

	@Autowired
	private IssueRepository issueRepo;

	@Autowired
	private BookRepository bookRepo;

	@Override
	public List<Issue> getAllIssue() {
		return issueRepo.findAll();
	}

	@Override
	public Issue getIssueById(int issueId) {
		return issueRepo.findById(issueId).get();
	}

	@Override
	public Book getBookById(int bookId) {
		return bookRepo.findById(bookId).get();
	}

	@Override
	public Issue findById(int issueId) {
		return issueRepo.findById(issueId).get();
	}

	@Override
	public Book issueBook(int BookId) {
		Book book = bookRepo.findById(BookId).orElse(null);
		if (book != null && book.getBook_copies() > 0) {
			book.setBook_copies(book.getBook_copies() - 1);
			bookRepo.save(book);
		}
		return book;
	}

	@Override
	public void addIssue(Issue issue) {
		issue.setBookStatus("LENDED");
		issueRepo.save(issue);
	}

	@Override
	public void returnBook(int issueBookId) {
		try {

			Optional<Book> optionalBook = bookRepo.findById(issueBookId);
			if (optionalBook.isPresent()) {
				Issue issue = issueRepo.findByBook(optionalBook.get());
				if (Objects.nonNull(issue)) {
					Book book = optionalBook.get();
					book.setBook_copies(book.getBook_copies() + 1); // Increment book copies
					bookRepo.save(book);
					issue.setBookStatus("RETURNED");
					issueRepo.save(issue);
				}
			} else {
				throw new IllegalArgumentException("Book not found with ID: " + issueBookId);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void deleteIssue(int issueId) {
		issueRepo.deleteById(issueId);

	}

	@Override
	public List<Issue> getIssuesByMemberIdAndBookId(long id, int book_id) {
		return issueRepo.findIssuesByIdAndBookId(id, book_id);
	}

	@Override
	public long getCountByMemberId(long id) {
		return issueRepo.countByMemberid(id);
	}

}
