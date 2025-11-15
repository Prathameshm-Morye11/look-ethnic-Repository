package com.look.ethnic.utils;

import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

@Component
public class ValidationUtils {

	public static void assertStringNotEmpty(String string, String fieldName) {
		if (!StringUtils.hasText(string)) {
//	            throw new PoxIllegalArgumentException(String.format("%s cannot be empty", fieldName), String.format("%s cannot be empty", fieldName));
			throw new IllegalArgumentException("");
		}
	}
}
