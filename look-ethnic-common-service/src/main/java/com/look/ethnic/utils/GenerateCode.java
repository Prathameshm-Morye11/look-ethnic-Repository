package com.look.ethnic.utils;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.look.ethnic.entity.Users;
import com.look.ethnic.service.UserService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class GenerateCode {

	private static final Logger LOGGER = LoggerFactory.getLogger("GenerateCode");

	private static UserService userService;

	public GenerateCode(final UserService userService) {
		GenerateCode.userService = userService;
	}

	public static String generateCode(Users user) throws JsonProcessingException {

		if (user.getCode() == null) {

			String fullName = user.getFirst_name() + user.getLast_name();
			String fullNameSubStr_5 = fullName.length() > 5 ? fullName.substring(0, 5) : fullName;
			String uniquePass = StringUtils.deleteWhitespace(fullNameSubStr_5) + generateFixedLengthRandomNumber(3);
			for (int i = 0; i < 10; i++) {
				Users users = null;
				users = userService.findByCode(uniquePass);
				if (users == null) {
					break;
				}
				uniquePass = StringUtils.deleteWhitespace(fullNameSubStr_5) + generateFixedLengthRandomNumber(3);
			}
			user.setCode(uniquePass);
		}
		return user.getCode();
	}

	public static String generateFixedLengthRandomNumber(long length) {
		if (length > 18) {
			throw new IllegalStateException("To many digits");
		}
		long tLen = (long) Math.pow(10, length - 1) * 9;
		long number = (long) (Math.random() * tLen) + (long) Math.pow(10, length - 1) * 1;

		String randomNumber = number + "";
		if (randomNumber.length() != length) {
			throw new IllegalStateException("The random number '" + randomNumber + "' is not '" + length + "' digits");
		}
		return randomNumber;
	}
}
