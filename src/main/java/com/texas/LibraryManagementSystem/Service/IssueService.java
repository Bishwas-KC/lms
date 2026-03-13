package com.texas.LibraryManagementSystem.Service;

import java.util.List;
import com.texas.LibraryManagementSystem.Model.Book;
import com.texas.LibraryManagementSystem.Model.Issue;

public interface IssueService {

	List<Issue> getAllIssue();

	Issue getIssueById(int issueId);

	void deleteIssue(int issueId);

	Book getBookById(int bookId);

	Issue findById(int issueId);

	public Book issueBook(int bookId);

	void addIssue(Issue issue);

	void returnBook(int issueBookId);

	public List<Issue> getIssuesByMemberIdAndBookId(long id, int book_id);
	
	public long getCountByMemberId(long id);

	//int getCountByMemberId(Long id);
}
