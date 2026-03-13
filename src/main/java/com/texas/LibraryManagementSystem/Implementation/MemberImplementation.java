package com.texas.LibraryManagementSystem.Implementation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.texas.LibraryManagementSystem.Model.Member;
import com.texas.LibraryManagementSystem.Service.MemberService;
import com.texas.LibraryManagementSystem.repositiory.MemberRepository;

@Service
public class MemberImplementation implements MemberService {

	@Autowired
	private MemberRepository repo;

	@Override
	public List<Member> getAllMember() {
		return repo.findAll();
	}

	@Override
	public Member findById(long id) {
		return repo.findById(id).get();
	}

	@Override
	public void addMember(Member member) {
		repo.save(member);
	}

	@Override
	public void updateMember(Member member) {
		repo.save(member);
		
	}

	@Override
	public void deleteMember(long id) {
		repo.deleteById(id);
		
	}

}
