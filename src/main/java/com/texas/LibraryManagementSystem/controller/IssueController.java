package com.texas.LibraryManagementSystem.controller;

import java.time.LocalDate;
import java.util.List;

import com.texas.LibraryManagementSystem.repositiory.IssueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.texas.LibraryManagementSystem.Model.Book;
import com.texas.LibraryManagementSystem.Model.Issue;
import com.texas.LibraryManagementSystem.Service.BookService;
import com.texas.LibraryManagementSystem.Service.IssueService;
import com.texas.LibraryManagementSystem.Service.MemberService;
import com.texas.LibraryManagementSystem.repositiory.BookRepository;

import jakarta.servlet.http.HttpSession;

@Controller
public class IssueController {

	@Autowired
	private IssueService issueSe;

	@Autowired
	private IssueRepository issueRepo;

	@Autowired
	private BookService bookSe;

	@Autowired
	private BookRepository bookRepo;

	@Autowired
	private MemberService memberSe;

	// Book issue controller
	@GetMapping("/issuebook")
	public String getIssueBook(Model model, HttpSession session) {
		if (session.getAttribute("validuser") == null) {
			return "login";
		}
		List<Book> listBook = bookSe.getAllBook();
		model.addAttribute("books", listBook);
		model.addAttribute("member", memberSe.getAllMember());
		model.addAttribute("today", LocalDate.now());
		return "issue/issueBook";
	}

	@PostMapping("/issuebooks")
	public String postIssueBook(@ModelAttribute Issue issue, Book book, Model model, HttpSession session) {
		if (session.getAttribute("validuser") == null) {
			return "login";
		}

		// Obtain the book ID from the Issue object
		int bookId = book.getBook_id();
		Book book1 = bookRepo.findById(bookId).orElse(null);

		List<Issue> existingIssues = issueSe.getIssuesByMemberIdAndBookId(issue.getMember().getId(),
				issue.getBook().getBook_id());

		if (issueSe.getCountByMemberId(issue.getMember().getId()) >= 5) {
			model.addAttribute("issueError", "Member Already Barrow Maximum Book");
			return "issue/issueBook";
		}
		if (!existingIssues.isEmpty()) {
			model.addAttribute("issueError", "This Member Already Barrow this book");
			return "issue/issueBook";
		}

		LocalDate today = LocalDate.now();

		if (book1 != null && book.getBook_copies() > 0) {
			if (issue.getReturn_date() == null || !issue.getReturn_date().isAfter(today)) {
				model.addAttribute("issueError", "Return date Can't be past date");
				return "issue/issueBook";
			}
			book1.setBook_copies(book.getBook_copies() - 1);
			bookRepo.save(book1);
			issueSe.addIssue(issue);
			model.addAttribute("issueError", "Issue Successfully");
		} else {
			model.addAttribute("issueError", "Book is Not avaliable");
		}

		// Save the issue and return the view
		return "issue/issueBook";
	}

	// issue Book list
	@GetMapping("/issuelist")
	public String getIssueList(Model model, HttpSession session) {
		if (session.getAttribute("validuser") == null) {
			return "login";
		}
		model.addAttribute("ilist", issueSe.getAllIssue());
		return "issue/issueList";
	}

	@GetMapping("/issue/return")
	public String getReturnBook(@RequestParam int issueBookId, HttpSession session) {
		if (session.getAttribute("validuser") == null) {
			return "login";
		}
		issueSe.returnBook(issueBookId);
		return "redirect:/issuelist"; // Redirect to book listing page after returning the book
	}

	// returned list
	@GetMapping("/returnlist")
	public String getReturnBook(Model model, HttpSession session) {
		if (session.getAttribute("validuser") == null) {
			return "login";
		}
		List<Issue> issueReturnList = issueRepo.findAllByBookStatus("RETURNED");
		model.addAttribute("rList", issueReturnList);
		return "return/returnList";
	}

	@GetMapping("/return/delete")
	public String getDeleteReturned(int returnedId) {
		issueSe.deleteIssue(returnedId);
		return "redirect:/returnlist";
	}

}
