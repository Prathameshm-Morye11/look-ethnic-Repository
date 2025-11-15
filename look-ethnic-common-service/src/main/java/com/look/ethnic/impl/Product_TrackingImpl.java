package com.look.ethnic.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

import com.look.ethnic.entity.BaseEntity;
import com.look.ethnic.entity.Product_Tracking;
import com.look.ethnic.service.Product_TrackingService;
import com.look.ethnic.utils.DateUtils;

@Service
public class Product_TrackingImpl implements Product_TrackingService {

	@Autowired
	private MongoTemplate mongoTemplate;

	@Override
	public Product_Tracking createProduct_Tracking(Product_Tracking product_tracking) {
		// TODO Auto-generated method stub
		LocalDateTime curDate = LocalDateTime.now();
		product_tracking.setCreation_date(curDate);
		product_tracking.setModification_date(curDate);
		product_tracking.setCreation_date_str(DateUtils.LocalDateTimeToString(curDate));
		product_tracking.setModification_date_str(DateUtils.LocalDateTimeToString(curDate));
		product_tracking = mongoTemplate.save(product_tracking, "PRODUCT_TRACKING");
		return product_tracking;
	}

	@Override
	public Product_Tracking updateProduct_Tracking(String id, Map<String, Object> fieldsToUpdate, String req_user_id) {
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
				Product_Tracking.class);
	}

	@Override
	public List<Product_Tracking> findAllProduct_Tracking(String user_id) {
		// TODO Auto-generated method stub
		Query query = new Query(Criteria.where(Product_Tracking.Fields.user_id).is(user_id));
		List<Product_Tracking> product_Tracking = mongoTemplate.find(query, Product_Tracking.class);
		return product_Tracking;
	}

	@Override
	public Product_Tracking findProduct_TrackingById(String id) {
		// TODO Auto-generated method stub
		Product_Tracking produtTracking = mongoTemplate.findById(id, Product_Tracking.class);
		return produtTracking;
	}

}
