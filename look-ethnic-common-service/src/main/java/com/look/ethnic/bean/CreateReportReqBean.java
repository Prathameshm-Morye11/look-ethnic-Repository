package com.look.ethnic.bean;

import com.look.ethnic.enums.FileType;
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
@ToString(callSuper = true)
public class CreateReportReqBean extends FindAllBase {

	/**
	 * 
	 */
	private static final long serialVersionUID = 2691645283929786263L;
	private String req_user_id;
	private ReportType report_type;
	private FileType file_type;
	private String status;
}
