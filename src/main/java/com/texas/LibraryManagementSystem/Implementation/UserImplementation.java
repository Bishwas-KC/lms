package com.texas.LibraryManagementSystem.Implementation;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import com.texas.LibraryManagementSystem.Model.User;
import com.texas.LibraryManagementSystem.Service.UserService;
import com.texas.LibraryManagementSystem.repositiory.UserRepo;

@Service
public class UserImplementation implements UserService {

	@Autowired
	private UserRepo userRepo;

	@Override
	public User getallUser(User user) {
		user.setPassword(DigestUtils.md5DigestAsHex(user.getPassword().getBytes()));
		user.setRole("LIBRARIAN");
		user.setStatus(false);
		return userRepo.save(user);
	}

	@Override
	public boolean checkEmail(String email) {
		return userRepo.existsByEmail(email);
	}

	@Override
	public List<User> getUsersWithStatusFalse() {
		return userRepo.findByStatusFalse();
	}

	@Override
	public void updateUser(int user_id) {
		Optional<User> request = userRepo.findById(user_id);
		if (request.isPresent()) {
			User user = request.get();
			user.setStatus(true);
			userRepo.save(user);
		}
	}

	@Override
	public void deleteUser(int user_id) {
		userRepo.deleteById(user_id);
		
	}

}
