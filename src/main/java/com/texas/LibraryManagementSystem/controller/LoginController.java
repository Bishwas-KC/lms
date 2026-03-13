package com.texas.LibraryManagementSystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.DigestUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.texas.LibraryManagementSystem.Model.User;
import com.texas.LibraryManagementSystem.Service.UserService;
import com.texas.LibraryManagementSystem.repositiory.UserRepo;
import com.texas.LibraryManagementSystem.utils.DashboardService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
public class LoginController {
	@Autowired
	private UserRepo userrep;
	@Autowired
	private UserService userSe;
	@Autowired
	private DashboardService dashboardService;


	@GetMapping("/")
	public String getLogin() {
		return "login";
	}

	@PostMapping("/Login")
	public String loginUser(@Valid @ModelAttribute User user, Model model, HttpSession session) {
		user.setPassword(DigestUtils.md5DigestAsHex(user.getPassword().getBytes()));
		User userobj = userrep.findByUsernameAndPassword(user.getUsername(), user.getPassword());
		if (userobj != null && userobj.isStatus()) {
			session.setAttribute("validuser", userobj);
			session.setMaxInactiveInterval(1000);

			if ("ADMIN".equals(userobj.getRole())) {
				// Fetch list of users for admin dashboard
				model.addAttribute("ulist", userSe.getUsersWithStatusFalse());
				return "adminDashboard";
			} else if ("LIBRARIAN".equals(userobj.getRole())) {
				model.addAttribute("totalBooks", dashboardService.getTotalBooks());
				model.addAttribute("totalMembers", dashboardService.getTotalMembers());
				model.addAttribute("totalIssuedBooks", dashboardService.getTotalIssuedBooks());
				model.addAttribute("totalFinedBooks", dashboardService.getTotalFinedBooks());
				model.addAttribute("totalReturnedBooks", dashboardService.getTotalReturnedBooks());
				return "home";
			}
		}
		// model.addAttribute("message", "username not found or user is inactive!!");
		session.setAttribute("loginError", "username not found or user is inactive!!");
		return "redirect:/";
	}

	@GetMapping("/logout")
	public String getLogout(HttpSession session) {
		session.invalidate();
		return "login";
	}

	@GetMapping("/profile")
	public String getMethodName(HttpSession session) {
		return "profile";
	}

}
