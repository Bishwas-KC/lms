package com.texas.LibraryManagementSystem.utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.texas.LibraryManagementSystem.repositiory.BookRepository;
import com.texas.LibraryManagementSystem.repositiory.IssueRepository;
import com.texas.LibraryManagementSystem.repositiory.MemberRepository;

@Service
public class DashboardService {

	@Autowired
	private BookRepository bookRepository;

	@Autowired
	private MemberRepository memberRepository;

	@Autowired
	private IssueRepository issueRepository;

	public int getTotalBooks() {
		return bookRepository.countBooksAsInt();
	}

	public long getTotalMembers() {
		return memberRepository.count();
	}

	public long getTotalIssuedBooks() {
		return issueRepository.countByBookStatus("LENDED");
	}

	public long getTotalFinedBooks() {
		return issueRepository.countByBookStatus("FINED");
	}

	public long getTotalReturnedBooks() {
		return issueRepository.countByBookStatus("RETURNED");
	}
}
