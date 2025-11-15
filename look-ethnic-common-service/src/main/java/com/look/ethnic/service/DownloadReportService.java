package com.look.ethnic.service;

import java.util.List;
import java.util.Map;

import com.look.ethnic.bean.CreateReportReqBean;
import com.look.ethnic.entity.Report_Download;

public interface DownloadReportService {

	public Report_Download createReport(Report_Download report_Download);

	public List<Report_Download> findAlltheReports(CreateReportReqBean request_data);

	public List<Report_Download> findAlltheReportsByStatus(String status);

	public Report_Download updateStatus(String id, Map<String, Object> fieldsToUpdate, String req_user_id);
}
