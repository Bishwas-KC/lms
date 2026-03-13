package com.texas.LibraryManagementSystem.repositiory;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.texas.LibraryManagementSystem.Model.User;
@Repository
public interface UserRepo extends JpaRepository<User, Integer> {
	
	User findByUsernameAndPassword(String un, String psw);

	public boolean existsByEmail(String email);
	
	User findByUsername(String username);
	
	List<User> findByStatusFalse();

}
