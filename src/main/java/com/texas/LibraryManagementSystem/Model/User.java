package com.texas.LibraryManagementSystem.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "user")
public class User {
	@Id
	@GeneratedValue
	@Column
	private int id;
	@NotBlank(message = "Cannot be Empty")
	@Column
	private String first_name;
	@NotBlank(message = "Cannot be Empty")
	@Column
	private String last_name;
	@NotBlank(message = "Cannot be Empty")
	@Column
	private long phone;
	@NotBlank(message = "Cannot be Empty")
	@Column
	private String email;
	@NotBlank(message = "Cannot be Empty")
	@Column
	private String username;
	@NotBlank(message = "Cannot be Empty")
	@Column
	private String password;

	private String role;

	private boolean status;

	public String getFirst_name() {
		return first_name;
	}

	public void setFirst_name(String first_name) {
		this.first_name = first_name;
	}

	public String getLast_name() {
		return last_name;
	}

	public void setLast_name(String last_name) {
		this.last_name = last_name;
	}

	public long getPhone() {
		return phone;
	}

	public void setPhone(long phone) {
		this.phone = phone;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public boolean isStatus() {
		return status;
	}

	public void setStatus(boolean status) {
		this.status = status;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	@Override
	public String toString() {
		return "User [id=" + id + ", first_name=" + first_name + ", last_name=" + last_name + ", phone=" + phone
				+ ", email=" + email + ", username=" + username + ", password=" + password + ", role=" + role
				+ ", status=" + status + "]";
	}

}
