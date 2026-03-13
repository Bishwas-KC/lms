package com.texas.LibraryManagementSystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.texas.LibraryManagementSystem.Service.UserService;
import com.texas.LibraryManagementSystem.utils.DashboardService;

import jakarta.servlet.http.HttpSession;

@Controller
public class AdminController {
	@Autowired
	private UserService userSe;
	@Autowired
	private DashboardService dashboardService;

	@GetMapping("/userRequest")
	public String getRequestUserList(Model model, HttpSession session) {
		if (session.getAttribute("validuser") == null) {
			return "login";
		}
		model.addAttribute("ulist", userSe.getUsersWithStatusFalse());
		return "adminDashboard";
	}

	@GetMapping("/user/request")
	public String getApproveUser(@RequestParam int user_id, HttpSession session) {
		if (session.getAttribute("validuser") == null) {
			return "login";
		}
		userSe.updateUser(user_id);
		return "redirect:/userRequest";
	}

	@GetMapping("/user/delete")
	public String getDeleteUser(@RequestParam int user_id, HttpSession session) {
		if (session.getAttribute("validuser") == null) {
			return "login";
		}
		userSe.deleteUser(user_id);
		return "redirect:/userRequest";
	}

	@GetMapping("/home")
	public String getHome(Model model,HttpSession session) {
		if (session.getAttribute("validuser") == null) {
			return "login";
		}
		model.addAttribute("totalBooks", dashboardService.getTotalBooks());
		model.addAttribute("totalMembers", dashboardService.getTotalMembers());
		model.addAttribute("totalIssuedBooks", dashboardService.getTotalIssuedBooks()+dashboardService.getTotalFinedBooks()+dashboardService.getTotalReturnedBooks());
		model.addAttribute("totalFinedBooks", dashboardService.getTotalFinedBooks());
		model.addAttribute("totalReturnedBooks", dashboardService.getTotalReturnedBooks());
		return "home";
	}

}
