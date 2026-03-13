package com.texas.LibraryManagementSystem.Service;

import java.util.List;

import com.texas.LibraryManagementSystem.Model.User;

public interface UserService {

	public User getallUser(User user);

	public boolean checkEmail(String email);

	public List<User> getUsersWithStatusFalse();

	void updateUser(int user_id);

	void deleteUser(int user_id);

}
