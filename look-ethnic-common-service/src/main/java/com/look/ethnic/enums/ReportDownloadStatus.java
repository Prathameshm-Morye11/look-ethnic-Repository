package com.look.ethnic.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ReportDownloadStatus {
	NOT_STARTED("not started"), IN_PROGRESS("generating report"), SUCCESS("Success"), ERROR("error"),
	ABORTED("aborted"), REFUNDED("refunded");

	private String desc;
}
