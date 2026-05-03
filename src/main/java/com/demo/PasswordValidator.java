package com.demo;

public class PasswordValidator {
	public boolean isValid(String password) {
		if (password == null) {
			throw new IllegalArgumentException("Password cannot be null");
		}
		if (password.isEmpty()) {
			throw new IllegalArgumentException("Password cannot be empty");
		}
		return password.length() >= 8 && password.matches(".*\\d.*");
	}
}
