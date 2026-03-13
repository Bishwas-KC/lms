package com.texas.LibraryManagementSystem.repositiory;

import org.springframework.data.jpa.repository.JpaRepository;

import com.texas.LibraryManagementSystem.Model.Member;

public interface MemberRepository extends JpaRepository<Member, Long> {
	 long count();

}
