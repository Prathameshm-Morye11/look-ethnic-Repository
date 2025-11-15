package com.look.ethnic.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.look.ethnic.bean.CategoriesResBean;
import com.look.ethnic.bean.SubCategoriesBean;
import com.look.ethnic.entity.BaseEntity;
import com.look.ethnic.entity.Categories;
import com.look.ethnic.entity.Sub_Categories;
import com.look.ethnic.entity.Users;
import com.look.ethnic.service.CategoriesService;
import com.look.ethnic.service.SubCategoriesService;
import com.look.ethnic.service.UserService;

@RestController
@RequestMapping("/SubCategoriesController")
public class SubCategoriesController {

	@Autowired
	private UserService userService;

	@Autowired
	private SubCategoriesService subCategoriesService;

	@Autowired
	private CategoriesService categoriesService;

	@PostMapping("/createSubCategory")
	public CategoriesResBean createSubCategory(@RequestBody SubCategoriesBean requestData)
			throws IllegalAccessException {

		String req_user_id = requestData.getReq_user_id();
		Users userReq = validateUser(req_user_id);

		Categories categories = categoriesService.findCategoryById(requestData.getCategory_id());
		if (categories != null) {
			Sub_Categories sub_categories = new Sub_Categories();
			sub_categories.setSub_category_name(requestData.getSubcategory_name());
			sub_categories.setSub_category_image(requestData.getSubcategory_image());
			sub_categories.setCategory_id(categories.getId());
			sub_categories.setCategory_code(categories.getCategory_code());
			sub_categories.setStatus(true);

			Sub_Categories createdsubCategories = subCategoriesService.createSubCategory(sub_categories);

		} else {
			throw new IllegalArgumentException("Invalid Category ID");
		}
		CategoriesResBean categoriesResBean = new CategoriesResBean();
		categoriesResBean.setMessage("Sub Category Created Successfully");

		return categoriesResBean;
	}

	@PostMapping("/updateSubCategory")
	public CategoriesResBean updateCategory(@RequestBody SubCategoriesBean requestData) throws IllegalAccessException {

		String req_user_id = requestData.getReq_user_id();
		Users userReq = validateUser(req_user_id);

		Sub_Categories reqSub_Categories = subCategoriesService.findSubCategoryById(requestData.getSub_category_id());

		if (reqSub_Categories == null) {
			throw new IllegalArgumentException("Invalid Sub Category");
		}

		Map<String, Object> fieldsToUpdate = new HashMap<>();
		if (requestData.getSubcategory_name() != null) {
			fieldsToUpdate.put(Sub_Categories.Fields.sub_category_name, requestData.getSubcategory_name());
		}
		if (requestData.getSubcategory_image() != null) {
			fieldsToUpdate.put(Sub_Categories.Fields.sub_category_image, requestData.getSubcategory_image());
		}

		Sub_Categories subcategories = subCategoriesService.updateSubCategory(requestData.getSub_category_id(),
				fieldsToUpdate, req_user_id);

		CategoriesResBean categoriesResBean = new CategoriesResBean();
		categoriesResBean.setMessage("Sub Category updated successfully");
		return categoriesResBean;
	}

	@PostMapping("/removeSubCategory")
	public CategoriesResBean deleteSubCategory(@RequestBody SubCategoriesBean requestData)
			throws IllegalAccessException {

		String req_user_id = requestData.getReq_user_id();
		Users userReq = validateUser(req_user_id);
		CategoriesResBean categoriesResBean = new CategoriesResBean();
		Sub_Categories reqSubCategory = subCategoriesService.findSubCategoryById(requestData.getSub_category_id());

		if (reqSubCategory == null) {
			throw new IllegalArgumentException("Invalid Sub Category");
		}

		Map<String, Object> fieldsToUpdate = new HashMap<>();
		fieldsToUpdate.put(Categories.Fields.status, false);
		fieldsToUpdate.put(BaseEntity.Fields.deleted, true);
		Sub_Categories updateSubCategory = subCategoriesService.updateSubCategory(reqSubCategory.getId(),
				fieldsToUpdate, requestData.getReq_user_id());

		if (updateSubCategory != null) {
			categoriesResBean.setMessage("Removed Sub category Successfully");
		}
		return categoriesResBean;
	}

	@PostMapping("/activateSubCategory")
	public CategoriesResBean activateSubCategory(@RequestBody SubCategoriesBean requestData)
			throws IllegalAccessException {
		String req_user_id = requestData.getReq_user_id();
		Users userReq = validateUser(req_user_id);
		CategoriesResBean categoriesResBean = new CategoriesResBean();
		Sub_Categories reqSubcategories = subCategoriesService.findSubCategoryById(requestData.getSub_category_id());

		if (reqSubcategories == null) {
			throw new IllegalArgumentException("Invalid Sub Category");
		}

		Map<String, Object> fieldsToUpdate = new HashMap<>();
		fieldsToUpdate.put(Categories.Fields.status, true);
		fieldsToUpdate.put(BaseEntity.Fields.deleted, false);
		Sub_Categories updateSubCategory = subCategoriesService.updateSubCategory(reqSubcategories.getId(),
				fieldsToUpdate, requestData.getReq_user_id());

		if (updateSubCategory != null) {
			categoriesResBean.setMessage("Activated Sub category Successfully");
		}
		return categoriesResBean;
	}

	public Users validateUser(String userId) throws IllegalAccessException {
		Users user = userService.findById(userId);
		if (user == null) {
			throw new IllegalAccessException("Invalid in_user_id");
		}
		return user;
	}
}
