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
import com.look.ethnic.entity.Sub_Categories;
import com.look.ethnic.service.SubCategoriesService;
import com.look.ethnic.utils.DateUtils;

@Service
public class Sub_CategoriesImpl implements SubCategoriesService {

	@Autowired
	private MongoTemplate mongoTemplate;

	@Override
	public Sub_Categories createSubCategory(Sub_Categories sub_category) {

		LocalDateTime curDate = LocalDateTime.now();
		sub_category.setCreation_date(curDate);
		sub_category.setModification_date(curDate);
		sub_category.setCreation_date_str(DateUtils.LocalDateTimeToString(curDate));
		sub_category.setModification_date_str(DateUtils.LocalDateTimeToString(curDate));
		sub_category.setSub_category_code(subcategoryCode());
		sub_category = mongoTemplate.save(sub_category, "SUB_CATEGORIES");
		return sub_category;
	}

	@Override
	public Sub_Categories updateSubCategory(String id, Map<String, Object> fieldsToUpdate, String req_user_id) {

		LocalDateTime curDate = LocalDateTime.now();
		Query query = new Query(Criteria.where("_id").is(id));
		Update update = new Update().set(BaseEntity.Fields.modification_date, curDate)
				.set(BaseEntity.Fields.modification_date_str, DateUtils.LocalDateTimeToString(curDate))
				.set(BaseEntity.Fields.modified_by, query).set(BaseEntity.Fields.modified_by, req_user_id);

		for (Map.Entry<String, Object> entry : fieldsToUpdate.entrySet()) {
			update.set(entry.getKey(), entry.getValue());
		}

		return mongoTemplate.findAndModify(query, update, FindAndModifyOptions.options().returnNew(true),
				Sub_Categories.class);
	}

	@Override
	public List<Sub_Categories> findAllSubCategories() {
		Criteria criteria = new Criteria().andOperator(Criteria.where(BaseEntity.Fields.deleted).is(false),
				Criteria.where(Sub_Categories.Fields.status).is(true));

		Query query = new Query(criteria);
		List<Sub_Categories> lstSubCategories = mongoTemplate.find(query, Sub_Categories.class);
		return lstSubCategories;
	}

//	@Override
//	public Sub_Categories deleteSubCategoies(String sub_category_id) {
//		// TODO Auto-generated method stub
//		Query query = new Query(Criteria.where(BaseEntity.Fields.id).is(sub_category_id));
//		Sub_Categories subcategoriesList = mongoTemplate.findOne(query, Sub_Categories.class);
//		return subcategoriesList;
//	}

	@Override
	public Sub_Categories findSubCategoryById(String sub_category_id) {

		Query query = new Query(Criteria.where(BaseEntity.Fields.id).is(sub_category_id));
		Sub_Categories subcategoriesList = mongoTemplate.findOne(query, Sub_Categories.class);
		return subcategoriesList;
	}

	@Override
	public Sub_Categories findSubCategoryByCode(String sub_category_code) {

		Query query = new Query(Criteria.where(Sub_Categories.Fields.sub_category_code).is(sub_category_code));
		Sub_Categories subcategoriesList = mongoTemplate.findOne(query, Sub_Categories.class);
		return subcategoriesList;
	}

	public String subcategoryCode() {

		int subcategoriesCount = mongoTemplate.findAll(Sub_Categories.class).size();
		String subcategorycode = "SUBCATEGORY" + String.format("%07d", subcategoriesCount + 1);
		return subcategorycode;
	}
}
