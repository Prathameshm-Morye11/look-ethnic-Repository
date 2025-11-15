package com.look.ethnic.entity;

import java.util.Map;

import org.springframework.data.mongodb.core.mapping.Document;

import com.look.ethnic.enums.FileType;
import com.look.ethnic.enums.ReportDownloadStatus;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@Document(collection = "REPORTS")
public class Reports {

	private String report_type;
	private Map<String, String> parameters;
	private String url;
	private FileType file_type = FileType.CSV;
	private ReportDownloadStatus status = ReportDownloadStatus.NOT_STARTED;
	private String user_id;
	private String error_msg;
	private String file_name;
}
