package com.look.ethnic.service;

import java.util.List;
import java.util.Map;

import com.look.ethnic.entity.Categories;

public interface CategoriesService {

	public Categories createCategory(Categories categories);

	public Categories updateCategory(String id, Map<String, Object> fieldsToUpdate, String req_user_id);

	public List<Categories> findAllCategories();

	public Categories deleteCategoies(String category_id);

	public Categories findCategoryById(String category_id);

	public Categories updateSubCategory(String category_id, String subcategory_code, Boolean status);

	public Categories findCategoryByCode(String category_code);
}
