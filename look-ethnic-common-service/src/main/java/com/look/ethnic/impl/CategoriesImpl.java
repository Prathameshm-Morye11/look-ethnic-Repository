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
import com.look.ethnic.entity.Categories;
import com.look.ethnic.service.CategoriesService;
import com.look.ethnic.utils.DateUtils;

@Service
public class CategoriesImpl implements CategoriesService {

	@Autowired
	private MongoTemplate mongoTemplate;

	@Override
	public Categories createCategory(Categories categories) {
		// TODO Auto-generated method stub
//		categories.setSub_categories(new ArrayList<Sub_Categories>());
		LocalDateTime curDate = LocalDateTime.now();
		categories.setCreation_date(curDate);
		categories.setModification_date(curDate);
		categories.setCreation_date_str(DateUtils.LocalDateTimeToString(curDate));
		categories.setModification_date_str(DateUtils.LocalDateTimeToString(curDate));
		categories.setCategory_code(categoryCode());
		categories = mongoTemplate.save(categories, "CATEGORIES");
		return categories;
	}

	@Override
	public Categories updateCategory(String id, Map<String, Object> fieldsToUpdate, String req_user_id) {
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
				Categories.class);
	}

	@Override
	public List<Categories> findAllCategories() {
		// TODO Auto-generated method stub

		Criteria criteria = new Criteria().andOperator(Criteria.where(BaseEntity.Fields.deleted).is(false),
				Criteria.where(Categories.Fields.status).is(true));

		Query query = new Query(criteria);
		List<Categories> lstCategories = mongoTemplate.find(query, Categories.class);
		return lstCategories;
	}

	@Override
	public Categories deleteCategoies(String category_id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Categories findCategoryById(String category_id) {
		// TODO Auto-generated method stub
		Query query = new Query(Criteria.where(BaseEntity.Fields.id).is(category_id));
		Categories categoriesList = mongoTemplate.findOne(query, Categories.class);
		return categoriesList;
	}

	@Override
	public Categories updateSubCategory(String category_id, String subcategory_code, Boolean status) {

		Query query = new Query(
				Criteria.where("_id").is(category_id).and("sub_categories.sub_category_code").is(subcategory_code));

		Update update = new Update().set("sub_categories.$.status", status);

		Categories updatedWishList = mongoTemplate.findAndModify(query, update,
				FindAndModifyOptions.options().returnNew(true), Categories.class);
		return updatedWishList;
	}

	@Override
	public Categories findCategoryByCode(String category_code) {
		// TODO Auto-generated method stub
		Query query = new Query(Criteria.where(Categories.Fields.category_code).is(category_code));
		Categories categoriesList = mongoTemplate.findOne(query, Categories.class);
		return categoriesList;
	}

	public String categoryCode() {

		int categoriesCount = mongoTemplate.findAll(Categories.class).size();
		String categorycode = "CATEGORY" + String.format("%05d", categoriesCount + 1);
		return categorycode;
	}

}
