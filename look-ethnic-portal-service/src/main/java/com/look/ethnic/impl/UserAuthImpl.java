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
import com.look.ethnic.entity.User_Auth;
import com.look.ethnic.service.UserAuthService;
import com.look.ethnic.utils.DateUtils;

@Service
public class UserAuthImpl implements UserAuthService {

	@Autowired
	private MongoTemplate mongoTemplate;

	@Override
	public User_Auth createAuth(User_Auth user_auth) {
		// TODO Auto-generated method stub
		LocalDateTime curDate = LocalDateTime.now();
		user_auth.setCreation_date(curDate);
		user_auth.setModification_date(curDate);
		user_auth.setCreation_date_str(DateUtils.LocalDateTimeToString(curDate));
		user_auth.setModification_date_str(DateUtils.LocalDateTimeToString(curDate));
		user_auth.setStatus(true);
		user_auth = mongoTemplate.save(user_auth, "USER_AUTH");
		return user_auth;
	}

	@Override
	public User_Auth findAuthByUserCode(String usercode) {
		// TODO Auto-generated method stub
		Query query = new Query(Criteria.where(User_Auth.Fields.user_code).is(usercode));
		query.with(Sort.by(Sort.Direction.DESC, BaseEntity.Fields.creation_date));
		User_Auth user_auth = mongoTemplate.findOne(query, User_Auth.class);
		return user_auth;
	}

	@Override
	public User_Auth updateUserAuth(String userAuthId, Map<String, Object> fieldsToUpdate, String req_user_id) {
		// TODO Auto-generated method stub
		LocalDateTime curDate = LocalDateTime.now();
		Query query = new Query(Criteria.where("_id").is(userAuthId));
		Update update = new Update().set(BaseEntity.Fields.modification_date, curDate)
				.set(BaseEntity.Fields.modification_date_str, DateUtils.LocalDateTimeToString(curDate))
				.set(BaseEntity.Fields.modified_by, query).set(BaseEntity.Fields.modified_by, req_user_id);

		for (Map.Entry<String, Object> entry : fieldsToUpdate.entrySet()) {
			update.set(entry.getKey(), entry.getValue());
		}

		return mongoTemplate.findAndModify(query, update, FindAndModifyOptions.options().returnNew(true),
				User_Auth.class);
	}
}
