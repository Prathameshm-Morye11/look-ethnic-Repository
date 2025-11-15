package com.look.ethnic.impl;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

import com.look.ethnic.bean.UserFindAllBean;
import com.look.ethnic.entity.BaseEntity;
import com.look.ethnic.entity.Users;
import com.look.ethnic.service.UserService;
import com.look.ethnic.utils.DateUtils;

@Service
public class UserImpl implements UserService {

	@Autowired
	private MongoTemplate mongoTemplate;

	@Override
	public Users createUser(Users user) {
		LocalDateTime curDate = LocalDateTime.now();
		user.setCreation_date(curDate);
		user.setModification_date(curDate);
		user.setCreation_date_str(DateUtils.LocalDateTimeToString(curDate));
		user.setModification_date_str(DateUtils.LocalDateTimeToString(curDate));
		user = mongoTemplate.save(user, "USERS");
		return user;
	}

	@Override
	public List<Users> findAllUsersByFilter(UserFindAllBean requestData) {

		Criteria criteria = new Criteria();
		if (requestData.getName() != null && !requestData.getName().isEmpty()) {
			String namePattern = ".*" + Pattern.quote(requestData.getName()) + ".*";
			Criteria nameCriteria = new Criteria().orOperator(
					Criteria.where(Users.Fields.first_name).regex(namePattern, "i"),
					Criteria.where(Users.Fields.last_name).regex(namePattern, "i"));
			criteria = criteria.andOperator(nameCriteria);
		}
		if (requestData.getEmail_id() != null && !requestData.getEmail_id().isEmpty()) {
			criteria = criteria.and(Users.Fields.email_id).is(requestData.getEmail_id());
		}
		if (requestData.getMobile_number() != null && !requestData.getMobile_number().isEmpty()) {
			criteria = criteria.and(Users.Fields.mobile_number).is(requestData.getMobile_number());
		}
		if (requestData.getStatus() != null && !requestData.getStatus().isEmpty()) {
			criteria = criteria.and(Users.Fields.status).is(requestData.getStatus());
		}
		if (requestData.getUser_type() != null && !requestData.getStatus().isEmpty()) {
			criteria = criteria.and(Users.Fields.user_type).is(requestData.getUser_type());
		}
		LocalDateTime fromDate = null;
		LocalDateTime toDate = null;
		Query query = null;

		if (requestData.getFrom_date() != null && requestData.getTo_date() != null) {

			fromDate = DateUtils.getLocalDateTimeFromLocalDate(LocalDate.parse(requestData.getFrom_date()));
			toDate = DateUtils.getLocalDateTimeFromLocalDate(LocalDate.parse(requestData.getTo_date()).plusDays(1));

			criteria = criteria.and(BaseEntity.Fields.creation_date).gte(fromDate).lte(toDate);
			query = new Query(criteria).with(PageRequest.of(requestData.getPage(), requestData.getSize(),
					Sort.by(Sort.Direction.DESC, BaseEntity.Fields.creation_date)));
		} else {
			query = new Query(criteria)
					.with(PageRequest.of(0, 25, Sort.by(Sort.Direction.DESC, BaseEntity.Fields.creation_date)));
		}

		List<Users> lstUsers = mongoTemplate.find(query, Users.class);
		return lstUsers;
	}

	@Override
	public Users findById(String id) {
		Users user = mongoTemplate.findById(new ObjectId(id), Users.class);
		return user;
	}

	@Override
	public Users updateUser(String id, Map<String, Object> fieldsToUpdate, String req_user_id) {
		// TODO Auto-generated method stub
		LocalDateTime curDate = LocalDateTime.now();
		Query query = new Query(Criteria.where("_id").is(id));
		Update update = new Update().set(BaseEntity.Fields.modification_date, curDate)
				.set(BaseEntity.Fields.modification_date_str, DateUtils.LocalDateTimeToString(curDate))
				.set(BaseEntity.Fields.modified_by, query).set(BaseEntity.Fields.modified_by, req_user_id);

		for (Map.Entry<String, Object> entry : fieldsToUpdate.entrySet()) {
			update.set(entry.getKey(), entry.getValue());
		}

		return mongoTemplate.findAndModify(query, update, FindAndModifyOptions.options().returnNew(true), Users.class);
	}

	@Override
	public Users findByCode(String code) {

		Query query = new Query(Criteria.where(Users.Fields.code).is(code));
		Users user = mongoTemplate.findOne(query, Users.class);
		return user;
	}

	@Override
	public Users findByFields(String username) {
		// TODO Auto-generated method stub

		Criteria criteria = new Criteria().orOperator(Criteria.where(Users.Fields.code).is(username),
				Criteria.where(Users.Fields.email_id).is(username),
				Criteria.where(Users.Fields.mobile_number).is(username));

		Query query = new Query(criteria);
		Users user = mongoTemplate.findOne(query, Users.class);
		return user;
	}

	@Override
	public Users findOne(UserFindAllBean requestData) {
		// TODO Auto-generated method stub
		Criteria criteria = new Criteria();
		Query query = null;
		String vendor_id = requestData.getVendor_id();
		if (vendor_id != null) {
			criteria = criteria.and(Users.Fields.vendor_id).is(vendor_id);
		}
		query = new Query(criteria);
		return mongoTemplate.findOne(query, Users.class);
	}
}
