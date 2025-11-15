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
import com.look.ethnic.entity.Products;
import com.look.ethnic.service.ProductService;
import com.look.ethnic.utils.DateUtils;

@Service
public class ProductImpl implements ProductService {

	@Autowired
	private MongoTemplate mongoTemplate;

	@Override
	public Products createProduct(Products product) {
		// TODO Auto-generated method stub
		LocalDateTime curDate = LocalDateTime.now();
		product.setCreation_date(curDate);
		product.setModification_date(curDate);
		product.setCreation_date_str(DateUtils.LocalDateTimeToString(curDate));
		product.setModification_date_str(DateUtils.LocalDateTimeToString(curDate));
		product.setProduct_code(productCode());
		product = mongoTemplate.save(product, "PRODUCTS");
		return product;
	}

	@Override
	public Products updateProduct(String id, Map<String, Object> fieldsToUpdate, String req_user_id) {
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
				Products.class);
	}

	@Override
	public List<Products> findAllProducts() {
		// TODO Auto-generated method stub
		Query query = new Query(Criteria.where("status").is(true));
		List<Products> lstProducts = mongoTemplate.find(query, Products.class);
		return lstProducts;
	}

	@Override
	public Products deleteProduct(String id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Products findProductByCode(String product_code) {
		// TODO Auto-generated method stub
		Query query = new Query(Criteria.where(Products.Fields.product_code).is(product_code));
		Products product = mongoTemplate.findOne(query, Products.class);
		return product;
	}

	public String productCode() {

		int productCount = mongoTemplate.findAll(Products.class).size();
		String productcode = "PRD" + String.format("%012d", productCount + 1);
		return productcode;
	}

	@Override
	public Products findProductById(String product_id) {
		// TODO Auto-generated method stub
		Query query = new Query(Criteria.where(BaseEntity.Fields.id).is(product_id));
		Products product = mongoTemplate.findOne(query, Products.class);
		return product;
	}

}
