package com.look.ethnic.enums;

import lombok.Getter;

public enum StatusType {

	APPROVED("approved"), REJECTED("rejected"), PENDING("pending"), REVISED_BY_ADMIN("revised");

	@Getter
	private String value;

	private StatusType(String value) {
		this.value = value;
	}
}
