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
import com.look.ethnic.entity.Orders;
import com.look.ethnic.service.OrdersService;
import com.look.ethnic.utils.DateUtils;

@Service
public class OrdersImpl implements OrdersService {

	@Autowired
	private MongoTemplate mongoTemplate;

	@Override
	public Orders createOrder(Orders order) {
		// TODO Auto-generated method stub
		LocalDateTime curDate = LocalDateTime.now();
		order.setCreation_date(curDate);
		order.setModification_date(curDate);
		order.setCreation_date_str(DateUtils.LocalDateTimeToString(curDate));
		order.setModification_date_str(DateUtils.LocalDateTimeToString(curDate));
		order = mongoTemplate.save(order, "ORDERS");
		return order;
	}

	@Override
	public Orders updateOrder(String id, Map<String, Object> fieldsToUpdate, String req_user_id) {
		// TODO Auto-generated method stub
		LocalDateTime curDate = LocalDateTime.now();
		Query query = new Query(Criteria.where("_id").is(id));
		Update update = new Update().set(BaseEntity.Fields.modification_date, curDate)
				.set(BaseEntity.Fields.modification_date_str, DateUtils.LocalDateTimeToString(curDate))
				.set(BaseEntity.Fields.modified_by, query).set(BaseEntity.Fields.modified_by, req_user_id);

		for (Map.Entry<String, Object> entry : fieldsToUpdate.entrySet()) {
			update.set(entry.getKey(), entry.getValue());
		}

		return mongoTemplate.findAndModify(query, update, FindAndModifyOptions.options().returnNew(true), Orders.class);
	}

	@Override
	public List<Orders> findOrder(String User_id) {
		// TODO Auto-generated method stub
		Query query = new Query(Criteria.where(Orders.Fields.user_id).is(User_id));
		List<Orders> orders = mongoTemplate.find(query, Orders.class);
		return orders;
	}

	@Override
	public Orders deleteOrder(String order_id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Orders> findByDates(LocalDateTime from_date, LocalDateTime to_date) {
		// TODO Auto-generated method stub
		Criteria criteria = new Criteria().andOperator(Criteria.where(BaseEntity.Fields.creation_date).gte(from_date),
				Criteria.where(BaseEntity.Fields.creation_date).lte(to_date));
		Query query = new Query(criteria);
		List<Orders> orders = mongoTemplate.find(query, Orders.class);
		return orders;
	}
}
