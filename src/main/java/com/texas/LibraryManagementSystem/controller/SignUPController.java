package com.texas.LibraryManagementSystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.texas.LibraryManagementSystem.Model.User;
import com.texas.LibraryManagementSystem.Service.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
public class SignUPController {
	@Autowired
	private UserService userService;

	@GetMapping("/signup")
	public String getSignUP() {
		return "signUP";
	}

	@PostMapping("/signedup")
	public String postSignUP(@ModelAttribute User user, HttpSession session) { // send through session message

		boolean f = userService.checkEmail(user.getEmail());
		if (f) {
			session.setAttribute("message", "Email Already Exists");
			return "signUP";
		} else {
			User users = userService.getallUser(user);
			if (users != null) {
				session.setAttribute("message", "Successfully Signup");
				return "login";

			} else {
				session.setAttribute("message", "Something is error");
			}
		}
		return "login";
	}
}
