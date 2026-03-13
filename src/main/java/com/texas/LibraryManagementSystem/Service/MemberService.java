package com.texas.LibraryManagementSystem.Service;

import java.util.List;

import com.texas.LibraryManagementSystem.Model.Member;

public interface MemberService {

	List<Member> getAllMember();

	Member findById(long id);

	void addMember(Member member);
	
	void updateMember(Member member);
	
	void deleteMember(long id);
	
	
}
