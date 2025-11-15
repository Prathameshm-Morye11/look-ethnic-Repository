package com.look.ethnic.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum FileType {
	CSV(".csv"), XLSX(".xlsx"), XLS(".xls");

	private String fileType;
}
