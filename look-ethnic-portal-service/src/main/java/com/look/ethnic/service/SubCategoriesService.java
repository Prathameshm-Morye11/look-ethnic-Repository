package com.look.ethnic.service;

import java.util.List;
import java.util.Map;

import com.look.ethnic.entity.Sub_Categories;

public interface SubCategoriesService {
	public Sub_Categories createSubCategory(Sub_Categories sub_category);

	public Sub_Categories updateSubCategory(String id, Map<String, Object> fieldsToUpdate, String req_user_id);

	public List<Sub_Categories> findAllSubCategories();

//	public Sub_Categories deleteSubCategoies(String sub_category_id);

	public Sub_Categories findSubCategoryById(String sub_category_id);

	public Sub_Categories findSubCategoryByCode(String sub_category_code);
}
