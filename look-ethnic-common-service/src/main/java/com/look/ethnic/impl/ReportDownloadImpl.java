package com.look.ethnic.impl;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

import com.look.ethnic.bean.CreateReportReqBean;
import com.look.ethnic.entity.BaseEntity;
import com.look.ethnic.entity.Report_Download;
import com.look.ethnic.service.DownloadReportService;
import com.look.ethnic.utils.DateUtils;

@Service
public class ReportDownloadImpl implements DownloadReportService {

	@Autowired
	private MongoTemplate mongoTemplate;

	@Override
	public Report_Download createReport(Report_Download report_Download) {

		LocalDateTime curDate = LocalDateTime.now();
		report_Download.setCreation_date(curDate);
		report_Download.setModification_date(curDate);
		report_Download.setCreation_date_str(DateUtils.LocalDateTimeToString(curDate));
		report_Download.setModification_date_str(DateUtils.LocalDateTimeToString(curDate));
		report_Download = mongoTemplate.save(report_Download, "REPORT_DOWNLOAD");
		return report_Download;
	}

	@Override
	public List<Report_Download> findAlltheReports(CreateReportReqBean request_data) {

		Criteria criteria = new Criteria().andOperator(
				Criteria.where(Report_Download.Fields.user_id).is(request_data.getReq_user_id()),
				Criteria.where(BaseEntity.Fields.deleted).is(false));

		LocalDateTime fromDate = null;
		LocalDateTime toDate = null;
		Query query = null;

		if (request_data.getFrom_date() != null && request_data.getTo_date() != null) {

			fromDate = DateUtils.getLocalDateTimeFromLocalDate(LocalDate.parse(request_data.getFrom_date()));
			toDate = DateUtils.getLocalDateTimeFromLocalDate(LocalDate.parse(request_data.getTo_date()).plusDays(1));

			criteria = criteria.and(BaseEntity.Fields.creation_date).gte(fromDate).lte(toDate);
			query = new Query(criteria).with(PageRequest.of(request_data.getPage(), request_data.getSize(),
					Sort.by(Sort.Direction.DESC, BaseEntity.Fields.creation_date)));
		} else {
			query = new Query(criteria)
					.with(PageRequest.of(0, 25, Sort.by(Sort.Direction.DESC, BaseEntity.Fields.creation_date)));
		}

		List<Report_Download> lstReportDownload = mongoTemplate.find(query, Report_Download.class);
		return lstReportDownload;
	}

	@Override
	public List<Report_Download> findAlltheReportsByStatus(String status) {

		Criteria criteria = new Criteria().andOperator(Criteria.where(Report_Download.Fields.status).is(status));

		Query query = new Query(criteria);
		List<Report_Download> lstReportDownload = mongoTemplate.find(query, Report_Download.class);
		return lstReportDownload;
	}

	@Override
	public Report_Download updateStatus(String id, Map<String, Object> fieldsToUpdate, String req_user_id) {
		
		LocalDateTime curDate = LocalDateTime.now();
		Query query = new Query(Criteria.where("_id").is(id));
		Update update = new Update().set(BaseEntity.Fields.modification_date, curDate)
				.set(BaseEntity.Fields.modification_date_str, DateUtils.LocalDateTimeToString(curDate))
				.set(BaseEntity.Fields.modified_by, query).set(BaseEntity.Fields.modified_by, req_user_id);

		for (Map.Entry<String, Object> entry : fieldsToUpdate.entrySet()) {
			update.set(entry.getKey(), entry.getValue());
		}

		return mongoTemplate.findAndModify(query, update, FindAndModifyOptions.options().returnNew(true),
				Report_Download.class);
	}
}
