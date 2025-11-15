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

import com.look.ethnic.bean.VendorFindAllBean;
import com.look.ethnic.entity.BaseEntity;
import com.look.ethnic.entity.Vendor;
import com.look.ethnic.service.VendorService;
import com.look.ethnic.utils.DateUtils;

@Service
public class VendorImpl implements VendorService {

	@Autowired
	private MongoTemplate mongoTemplate;

	@Override
	public Vendor createVendor(Vendor vendor) {
		// TODO Auto-generated method stub
		LocalDateTime curDate = LocalDateTime.now();
		vendor.setCreation_date(curDate);
		vendor.setModification_date(curDate);
		vendor.setCreation_date_str(DateUtils.LocalDateTimeToString(curDate));
		vendor.setModification_date_str(DateUtils.LocalDateTimeToString(curDate));
		vendor = mongoTemplate.save(vendor, "VENDOR");
		return vendor;
	}

	@Override
	public Vendor updateVendor(String id, Map<String, Object> fieldsToUpdate, String req_user_id) {
		// TODO Auto-generated method stub
		LocalDateTime curDate = LocalDateTime.now();
		Query query = new Query(Criteria.where("_id").is(id));
		Update update = new Update().set(BaseEntity.Fields.modification_date, curDate)
				.set(BaseEntity.Fields.modification_date_str, DateUtils.LocalDateTimeToString(curDate))
				.set(BaseEntity.Fields.modified_by, query).set(BaseEntity.Fields.modified_by, req_user_id);

		for (Map.Entry<String, Object> entry : fieldsToUpdate.entrySet()) {
			update.set(entry.getKey(), entry.getValue());
		}

		return mongoTemplate.findAndModify(query, update, FindAndModifyOptions.options().returnNew(true), Vendor.class);
	}

	@Override
	public List<Vendor> findAllVendor(VendorFindAllBean requestData) {
		// TODO Auto-generated method stub
		Criteria criteria = new Criteria();
		LocalDateTime fromDate = null;
		LocalDateTime toDate = null;
		Query query = null;

		if (requestData.getVendor_code() != null) {
			criteria = criteria.and(Vendor.Fields.code).is(requestData.getVendor_code());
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
		List<Vendor> vendor = mongoTemplate.find(query, Vendor.class);
		return vendor;
	}

	@Override
	public Vendor findByCode(String code) {
		// TODO Auto-generated method stub
		Query query = new Query(Criteria.where(Vendor.Fields.code).is(code));
		Vendor vendor = mongoTemplate.findOne(query, Vendor.class);
		return vendor;
	}

	@Override
	public Vendor findById(String vendor_id) {
		// TODO Auto-generated method stub
		Vendor vendor = mongoTemplate.findById(vendor_id, Vendor.class);
		return vendor;
	}

}
