package com.look.ethnic.bean;

import com.look.ethnic.enums.FileType;
import com.look.ethnic.enums.ReportDownloadStatus;
import com.look.ethnic.enums.ReportType;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class FindAllReportResBean {

	private ReportType report_type;
	private String user_id;
	private String url;
	private String err_msg;
	private FileType file_type = FileType.CSV;
	private ReportDownloadStatus status = ReportDownloadStatus.NOT_STARTED;
	private String file_size;
	private String file_name;
}
