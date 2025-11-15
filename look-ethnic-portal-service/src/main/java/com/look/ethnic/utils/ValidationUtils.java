package com.look.ethnic.utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.look.ethnic.entity.Users;
import com.look.ethnic.service.UserService;

@Component
public class ValidationUtils {

	@Autowired
	private static UserService userService;

	public static Users validateUser(String userId) throws IllegalAccessException {

		Users user = userService.findById(userId);
		if (user == null) {
			throw new IllegalAccessException("Invalid in_user_id");
		}

		return user;
	}
}
