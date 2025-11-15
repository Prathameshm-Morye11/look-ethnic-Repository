package com.look.ethnic.enums;

import lombok.Getter;

public enum UserType {

	ADMIN("admin"), VENDOR("vendor"), WHOLESALER("wholesaler");

	@Getter
	private String value;

	private UserType(String value) {
		this.value = value;
	}

}