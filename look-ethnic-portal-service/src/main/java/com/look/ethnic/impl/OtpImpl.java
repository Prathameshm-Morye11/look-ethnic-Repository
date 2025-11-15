package com.look.ethnic.impl;

import java.time.LocalDateTime;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

import com.look.ethnic.entity.BaseEntity;
import com.look.ethnic.entity.Otp;
import com.look.ethnic.service.OtpService;
import com.look.ethnic.utils.DateUtils;

@Service
public class OtpImpl implements OtpService {

	@Autowired
	private MongoTemplate mongoTemplate;

	@Override
	public Otp createOtp(Otp otp) {
		// TODO Auto-generated method stub
		LocalDateTime curDate = LocalDateTime.now();
		otp.setCreation_date(curDate);
		otp.setModification_date(curDate);
		otp.setCreation_date_str(DateUtils.LocalDateTimeToString(curDate));
		otp.setModification_date_str(DateUtils.LocalDateTimeToString(curDate));
		otp = mongoTemplate.save(otp, "OTP");
		return otp;
	}

	@Override
	public Otp findOtp(String username) {
		// TODO Auto-generated method stub

		Criteria criteria = new Criteria();

		Criteria criteriaUserName = new Criteria().orOperator(Criteria.where(Otp.Fields.user_code).is(username),
				Criteria.where(Otp.Fields.email_id).is(username), Criteria.where(Otp.Fields.mobile_no).is(username),
				Criteria.where(Otp.Fields.status).is(true), Criteria.where(Otp.Fields.is_verified).is(false));

		criteria = criteria.andOperator(criteriaUserName)
				.andOperator(Criteria.where(Otp.Fields.expiry_date).gte(LocalDateTime.now()));

		Query query = new Query(criteria).with(Sort.by(Sort.Direction.DESC, BaseEntity.Fields.creation_date));
		Otp otp = mongoTemplate.findOne(query, Otp.class);
		return otp;
	}

	@Override
	public Otp findOtpByUserId(String username, int otp) {

		Criteria criteria = new Criteria();

		Criteria criteriaUserName = new Criteria().orOperator(Criteria.where(Otp.Fields.user_code).is(username),
				Criteria.where(Otp.Fields.email_id).is(username), Criteria.where(Otp.Fields.mobile_no).is(username));
		criteria = criteria.andOperator(criteriaUserName).and(Otp.Fields.otp).is(otp).and(Otp.Fields.is_verified)
				.is(false).and(Otp.Fields.status).is(true);

		Query query = new Query(criteria).with(Sort.by(Sort.Direction.DESC, BaseEntity.Fields.creation_date));
		Otp otpDb = mongoTemplate.findOne(query, Otp.class);
		return otpDb;
	}

	@Override
	public Otp updateOtp(String otpId, Map<String, Object> fieldsToUpdate, String req_user_id) {
		// TODO Auto-generated method stub
		LocalDateTime curDate = LocalDateTime.now();
		Query query = new Query(Criteria.where("_id").is(otpId));
		Update update = new Update().set(BaseEntity.Fields.modification_date, curDate)
				.set(BaseEntity.Fields.modification_date_str, DateUtils.LocalDateTimeToString(curDate))
				.set(BaseEntity.Fields.modified_by, query).set(BaseEntity.Fields.modified_by, req_user_id);

		for (Map.Entry<String, Object> entry : fieldsToUpdate.entrySet()) {
			update.set(entry.getKey(), entry.getValue());
		}

		return mongoTemplate.findAndModify(query, update, FindAndModifyOptions.options().returnNew(true), Otp.class);
	}

}
