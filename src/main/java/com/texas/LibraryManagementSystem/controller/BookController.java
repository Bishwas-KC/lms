package com.texas.LibraryManagementSystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.texas.LibraryManagementSystem.Model.Book;
import com.texas.LibraryManagementSystem.Service.BookService;

import jakarta.servlet.http.HttpSession;

@Controller
public class BookController {

	@Autowired
	private BookService bookSe;

	// addBook
	@GetMapping("/addbook")
	public String getBook(HttpSession session) {
		if (session.getAttribute("validuser") == null) {
			return "login";
		}
		return "/book/addBook";
	}

	@PostMapping("/addedbook")
	public String postBook(@ModelAttribute Book bok, Model model, HttpSession session) {
		if (session.getAttribute("validuser") == null) {
			return "login";
		}
		String bookTitle = bok.getBook_title();
		boolean f = bookSe.existsByTitle(bookTitle);
		if (f) {
			model.addAttribute("bookMessage", "Book is already avaliable");
			return "/book/addBook";
		}
		if (bok.getBook_copies() >= 1 && bok.getBook_price() > 100) {
			bookSe.addBook(bok);
			model.addAttribute("bookSuccess", "Book Added Successfully");
			return "/book/addBook";
		}
		model.addAttribute("bookMessage", "Book price and number of Copies Cannot be negative");
		return "/book/addBook";
	}

	// listBook
	@GetMapping("/listbook")
	public String getBookList(Model model, HttpSession session) {
		if (session.getAttribute("validuser") == null) {
			return "login";
		}
//		model.addAttribute("dlist", bookSe.getAllBook());
//		return "/book/listBook";
		return findPaginated(1, model);
	}

	// Edit|Delete Books
	@GetMapping("/book/delete")
	public String getDelete(@RequestParam int id, HttpSession session) {
		if (session.getAttribute("validuser") == null) {
			return "login";
		}
		bookSe.deleteBook(id);
		return "redirect:/listbook";
	}

	@GetMapping("/book/edit")
	public String getEdit(@RequestParam int id, Model model, HttpSession session) {
		if (session.getAttribute("validuser") == null) {
			return "login";
		}
		model.addAttribute("bookModel", bookSe.getBookById(id));
		return "/book/bookEdit";
	}

	@PostMapping("/book/update")
	public String postUpdateBook(@ModelAttribute Book bok, HttpSession session) {
		if (session.getAttribute("validuser") == null) {
			return "login";
		}
		bookSe.updateBook(bok);
		return "redirect:/listbook";
	}

	// Search Book
	@GetMapping("/search")
	public String getSearch(HttpSession session) {
		if (session.getAttribute("validuser") == null) {
			return "login";
		}
		return "searchList";
	}

	@PostMapping("/title")
	public String getSearch(Model model, Book bok, @Param("keyword") String keyword, HttpSession session) {
		if (session.getAttribute("validuser") == null) {
			return "login";
		}
		if (keyword != null) {
			List<Book> result = bookSe.getByKeyword(keyword);
			if (result.isEmpty()) {
				model.addAttribute("notFound", "Not Found!!");
			}
			model.addAttribute("searchlist", result);
		}
		return "searchList";
	}

	// FindPage
	@GetMapping("/page/{pageNumber}")
	public String findPaginated(@PathVariable(value = "pageNumber") int pageNumber, Model model) {

		int pageSize = 8;
		Page<Book> page = bookSe.findPaginated(pageNumber, pageSize);
		List<Book> bookList = page.getContent();
		model.addAttribute("currentPage", pageNumber);
		model.addAttribute("totalPage", page.getTotalPages());
		model.addAttribute("totalItem", page.getTotalElements());
		model.addAttribute("bList", bookList);
		return "/book/listBook";
	}

}
