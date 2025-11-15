package com.look.ethnic.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.look.ethnic.bean.CategoriesBean;
import com.look.ethnic.bean.CategoriesResBean;
import com.look.ethnic.bean.FindAllBean;
import com.look.ethnic.entity.BaseEntity;
import com.look.ethnic.entity.Categories;
import com.look.ethnic.entity.Users;
import com.look.ethnic.service.CategoriesService;
import com.look.ethnic.service.UserService;

@RestController
@RequestMapping("/CategoriesController")
public class CategoriesController {

	@Autowired
	private UserService userService;

	@Autowired
	private CategoriesService categoriesService;

	@PostMapping("/createCategory")
	public CategoriesResBean createCategory(@RequestBody CategoriesBean requestData) throws IllegalAccessException {

		String req_user_id = requestData.getReq_user_id();
		Users userReq = validateUser(req_user_id);

		Categories categories = new Categories();
		categories.setCategory_name(requestData.getCategory_name());
		categories.setCategory_image(requestData.getCategory_image());
		categories.setStatus(true);
		Categories createdCategories = categoriesService.createCategory(categories);

		CategoriesResBean categoriesResBean = new CategoriesResBean();
		categoriesResBean.setMessage("New Category added successfully");
		return categoriesResBean;
	}

	@PostMapping("/updateCategory")
	public CategoriesResBean updateCategory(@RequestBody CategoriesBean requestData) throws IllegalAccessException {

		String req_user_id = requestData.getReq_user_id();
		Users userReq = validateUser(req_user_id);

		String category_id = requestData.getCategory_id();

		if (category_id == null) {
			throw new IllegalArgumentException("Category Id is mandatory");
		}

		Categories reqCategary = categoriesService.findCategoryById(category_id);

		if (reqCategary == null) {
			throw new IllegalArgumentException("Invalid Category Id");
		}

		Map<String, Object> fieldsToUpdate = new HashMap<>();
		if (requestData.getCategory_name() != null) {
			fieldsToUpdate.put(Categories.Fields.category_name, requestData.getCategory_name());
		}
		if (requestData.getCategory_image() != null) {
			fieldsToUpdate.put(Categories.Fields.category_image, requestData.getCategory_image());
		}

		Categories categoriesUpdated = categoriesService.updateCategory(requestData.getCategory_id(), fieldsToUpdate,
				req_user_id);

		CategoriesResBean categoriesResBean = new CategoriesResBean();
		categoriesResBean.setMessage("Category updated successfully");
		return categoriesResBean;
	}

	@PostMapping("/findAllCategory")
	public FindAllBean findAllCategory(@RequestBody CategoriesBean requestData) throws IllegalAccessException {

		String req_user_id = requestData.getReq_user_id();
		Users userReq = validateUser(req_user_id);
		List<Categories> lstCategories = categoriesService.findAllCategories();
		FindAllBean result = new FindAllBean();
		result.setFindAllData(lstCategories);
		return result;
	}

	@PostMapping("/deleteCategory")
	public CategoriesResBean deleteCategory(@RequestBody CategoriesBean requestData) throws IllegalAccessException {

		String req_user_id = requestData.getReq_user_id();
		Users userReq = validateUser(req_user_id);
		CategoriesResBean categoriesResBean = new CategoriesResBean();
		Categories reqCategory = categoriesService.findCategoryById(requestData.getCategory_id());

		if (reqCategory == null) {
			throw new IllegalArgumentException("Invalid Category Id");
		}

		Map<String, Object> fieldsToUpdate = new HashMap<>();
		fieldsToUpdate.put(Categories.Fields.status, false);
		fieldsToUpdate.put(BaseEntity.Fields.deleted, true);
		Categories updateCategory = categoriesService.updateCategory(reqCategory.getId(), fieldsToUpdate,
				requestData.getReq_user_id());

		categoriesResBean.setMessage("Category " + reqCategory.getCategory_name() + " is deleted Successfully");

		return categoriesResBean;
	}

	@PostMapping("/activateCategory")
	public CategoriesResBean activateCategory(@RequestBody CategoriesBean requestData) throws IllegalAccessException {

		String req_user_id = requestData.getReq_user_id();
		Users userReq = validateUser(req_user_id);
		CategoriesResBean categoriesResBean = new CategoriesResBean();
		Categories reqCategory = categoriesService.findCategoryById(requestData.getCategory_id());

		if (reqCategory == null) {
			throw new IllegalArgumentException("Invalid Category Id");
		}

		Map<String, Object> fieldsToUpdate = new HashMap<>();
		fieldsToUpdate.put(Categories.Fields.status, true);
		fieldsToUpdate.put(BaseEntity.Fields.deleted, false);
		Categories updateCategory = categoriesService.updateCategory(reqCategory.getId(), fieldsToUpdate,
				requestData.getReq_user_id());

		categoriesResBean.setMessage("Category " + reqCategory.getCategory_name() + " is activated Successfully");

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
