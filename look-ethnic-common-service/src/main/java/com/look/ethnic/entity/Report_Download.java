package com.look.ethnic.entity;

import java.util.Map;

import org.springframework.data.mongodb.core.mapping.Document;

import com.look.ethnic.enums.FileType;
import com.look.ethnic.enums.ReportDownloadStatus;
import com.look.ethnic.enums.ReportType;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldNameConstants;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "REPORT_DOWNLOAD")
@FieldNameConstants
public class Report_Download extends BaseEntity {

	private static final long serialVersionUID = 3648001632088946414L;
	private ReportType report_type;
	private String user_id;
	private Map<String, String> parameters;
	private String url;
	private String err_msg;
	private FileType file_type = FileType.CSV;
	private ReportDownloadStatus status = ReportDownloadStatus.NOT_STARTED;
	private String file_size;
	private String file_name;
}
