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

import com.look.ethnic.bean.WholesalerFindAllBean;
import com.look.ethnic.entity.BaseEntity;
import com.look.ethnic.entity.Vendor;
import com.look.ethnic.entity.Wholesaler;
import com.look.ethnic.service.WholesalerService;
import com.look.ethnic.utils.DateUtils;

@Service
public class WhosalerImpl implements WholesalerService {

	@Autowired
	private MongoTemplate mongoTemplate;

	@Override
	public Wholesaler createWholesaler(Wholesaler wholesaler) {
		// TODO Auto-generated method stub
		LocalDateTime curDate = LocalDateTime.now();
		wholesaler.setCreation_date(curDate);
		wholesaler.setModification_date(curDate);
		wholesaler.setCreation_date_str(DateUtils.LocalDateTimeToString(curDate));
		wholesaler.setModification_date_str(DateUtils.LocalDateTimeToString(curDate));
		wholesaler = mongoTemplate.save(wholesaler, "WHOLESALER");
		return wholesaler;
	}

	@Override
	public Wholesaler updateWholesaler(String id, Map<String, Object> fieldsToUpdate, String req_user_id) {
		// TODO Auto-generated method stub
		LocalDateTime curDate = LocalDateTime.now();
		Query query = new Query(Criteria.where("_id").is(id));
		Update update = new Update().set(BaseEntity.Fields.modification_date, curDate)
				.set(BaseEntity.Fields.modification_date_str, DateUtils.LocalDateTimeToString(curDate))
				.set(BaseEntity.Fields.modified_by, query).set(BaseEntity.Fields.modified_by, req_user_id);

		for (Map.Entry<String, Object> entry : fieldsToUpdate.entrySet()) {
			update.set(entry.getKey(), entry.getValue());
		}

		return mongoTemplate.findAndModify(query, update, FindAndModifyOptions.options().returnNew(true),
				Wholesaler.class);
	}

	@Override
	public List<Wholesaler> findWholesaler(WholesalerFindAllBean requestData) {
		// TODO Auto-generated method stub
		Criteria criteria = new Criteria();
		LocalDateTime fromDate = null;
		LocalDateTime toDate = null;
		Query query = null;

		if (requestData.getWholesaler_code() != null) {
			criteria = criteria.and(Vendor.Fields.code).is(requestData.getWholesaler_code());
		}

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
		List<Wholesaler> wholesaler = mongoTemplate.find(query, Wholesaler.class);
		return wholesaler;
	}

	@Override
	public Wholesaler findByCode(String code) {
		// TODO Auto-generated method stub
		Query query = new Query(Criteria.where(Wholesaler.Fields.code).is(code));
		Wholesaler wholesaler = mongoTemplate.findOne(query, Wholesaler.class);
		return wholesaler;
	}
}
