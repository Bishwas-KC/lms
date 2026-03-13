package com.texas.LibraryManagementSystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.texas.LibraryManagementSystem.Model.Member;
import com.texas.LibraryManagementSystem.Service.MemberService;

import jakarta.servlet.http.HttpSession;

@Controller
public class MemberController {

	@Autowired
	private MemberService service;

	@GetMapping("/addmember")
	public String getMember(HttpSession session) {
		if (session.getAttribute("validuser") == null) {
			return "login";
		}
		return "/member/addMember";
	}

	@PostMapping("/addmember")
	public String postAddMember(Member member, HttpSession session) {
		if (session.getAttribute("validuser") == null) {
			return "login";
		}
		service.addMember(member);
		return "redirect:/addmember";
	}

	@GetMapping("/memberlist")
	public String getMemberList(Model model, HttpSession session) {
		if (session.getAttribute("validuser") == null) {
			return "login";
		}
		model.addAttribute("mlist", service.getAllMember());
		return "/member/listMember";
	}

	// Edit | Delete | Update
	@GetMapping("/member/delete")
	public String getDelete(long id, HttpSession session) {
		if (session.getAttribute("validuser") == null) {
			return "login";
		}
		service.deleteMember(id);
		return "redirect:/memberlist";
	}

	@GetMapping("/member/edit")
	public String getEdit(long id, Model model, HttpSession session) {
		if (session.getAttribute("validuser") == null) {
			return "login";
		}
		model.addAttribute("memberModel", service.findById(id));
		return "/member/editMember";
	}

	@PostMapping("/member/update")
	public String postUpdate(Member member, HttpSession session) {
		if (session.getAttribute("validuser") == null) {
			return "login";
		}
		service.updateMember(member);
		return "redirect:/memberlist";
	}

}
