package com.look.ethnic.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.look.ethnic.bean.FindAllBean;
import com.look.ethnic.bean.ProductReqBean;
import com.look.ethnic.bean.ProductResBean;
import com.look.ethnic.entity.BaseEntity;
import com.look.ethnic.entity.Categories;
import com.look.ethnic.entity.Orders;
import com.look.ethnic.entity.Products;
import com.look.ethnic.entity.Sub_Categories;
import com.look.ethnic.entity.Users;
import com.look.ethnic.enums.UserType;
import com.look.ethnic.service.CategoriesService;
import com.look.ethnic.service.OrdersService;
import com.look.ethnic.service.ProductService;
import com.look.ethnic.service.SubCategoriesService;
import com.look.ethnic.service.UserService;

@RestController
@RequestMapping("/ProductController")
public class ProductController {

	@Autowired
	private UserService userService;

	@Autowired
	private CategoriesService categoriesService;

	@Autowired
	private SubCategoriesService subCategoriesService;

	@Autowired
	private ProductService productService;

	@Autowired
	private OrdersService ordersService;

	@PostMapping("/createProduct")
	public ProductResBean createProduct(@RequestBody ProductReqBean requestData) throws IllegalAccessException {

		String req_user_id = requestData.getReq_user_id();
		Users userReq = validateUser(req_user_id);

		if (!userReq.getUser_type().equals(UserType.ADMIN)) {
			throw new IllegalArgumentException("Only Admin can Create Product");
		}

		String subCategory_id = requestData.getSub_category_id();
		String category_id = requestData.getCategory_id();

		if (!StringUtils.hasText(category_id)) {
			throw new IllegalArgumentException("Category is mandatory");
		}

		if (!StringUtils.hasText(subCategory_id)) {
			throw new IllegalArgumentException("Sub Category is mandatory");
		}

		Sub_Categories subCategories = subCategoriesService.findSubCategoryById(subCategory_id);
		if (subCategories == null) {
			throw new IllegalArgumentException("Invalid Sub Category");
		}

		Categories reqCategories = categoriesService.findCategoryById(category_id);
		if (reqCategories == null) {
			throw new IllegalArgumentException("Invalid Category");
		}

		Products product = new Products();

		product.setCategory_code(reqCategories.getCategory_code());
		product.setSub_category_code(subCategories.getSub_category_code());
		product.setCategory_id(reqCategories.getId());
		product.setSub_category_id(subCategories.getId());
		product.setProduct_name(requestData.getProduct_name());
		product.setProduct_image(requestData.getProduct_image());
		product.setGross_amount(requestData.getGross_amount());
		product.setDiscount(requestData.getDiscount());
		product.setNet_amount(requestData.getNet_amount());
		product.setNew_product(true);
		product.setTax(requestData.getTax());
		product.setQuantity(requestData.getQuantity());
		product.setStatus(true);

		Products createdProduct = productService.createProduct(product);

		Orders order = new Orders();
		order.setProduct_code(createdProduct.getProduct_code());
		order.setProduct_name(createdProduct.getProduct_name());
		order.setAddress(requestData.getAddress());
		order.setCity(requestData.getCity());
		order.setState(requestData.getState());
		order.setPin_code(requestData.getPin_code());
		order.setCountry(requestData.getCountry());
		order.setGross_amount(requestData.getGross_amount());
		order.setDiscount(requestData.getDiscount());
		order.setNet_amount(requestData.getNet_amount());
		order.setTax(requestData.getTax());
		order.setCountry_code(requestData.getCountry_code());
		order.setCurrency_code(requestData.getCurrency_code());

		Orders orderCreated = ordersService.createOrder(order);

		ProductResBean productResBean = new ProductResBean();
		productResBean.setMessage("Product is placed Successfully");

		return productResBean;
	}

	@PostMapping("/updateProduct")
	public ProductResBean updateProduct(@RequestBody ProductReqBean requestData) throws IllegalAccessException {

		String req_user_id = requestData.getReq_user_id();
		Users userReq = validateUser(req_user_id);

		if (!userReq.getUser_type().equals(UserType.ADMIN)) {
			throw new IllegalArgumentException("Only Admin can Create Product");
		}

		String subCategory_id = requestData.getSub_category_id();
		String category_id = requestData.getCategory_id();
		String product_id = requestData.getProduct_id();

		if (!StringUtils.hasText(category_id)) {
			throw new IllegalArgumentException("Category is mandatory");
		}

		if (!StringUtils.hasText(subCategory_id)) {
			throw new IllegalArgumentException("Sub Category is mandatory");
		}

		if (!StringUtils.hasText(product_id)) {
			throw new IllegalArgumentException("Product Id is mandatory");
		}

		Sub_Categories subCategories = subCategoriesService.findSubCategoryById(subCategory_id);
		if (subCategories == null) {
			throw new IllegalArgumentException("Invalid Sub Category");
		}

		Categories reqCategories = categoriesService.findCategoryById(category_id);
		if (reqCategories == null) {
			throw new IllegalArgumentException("Invalid Category");
		}

		Products reqProduct = productService.findProductById(product_id);
		if (reqProduct == null) {
			throw new IllegalArgumentException("Invalid Product Id");
		}

		Map<String, Object> fieldsToUpdate = new HashMap<>();
		if (requestData.getProduct_image() != null) {
			fieldsToUpdate.put(Products.Fields.product_image, requestData.getProduct_image());
		}
		if (requestData.getGross_amount() != null) {
			fieldsToUpdate.put(Products.Fields.gross_amount, requestData.getGross_amount());
		}
		if (requestData.getDiscount() != null) {
			fieldsToUpdate.put(Products.Fields.discount, requestData.getDiscount());
		}

		Products product = productService.updateProduct(requestData.getProduct_id(), fieldsToUpdate, req_user_id);
		ProductResBean productResBean = new ProductResBean();
		productResBean.setMessage("Product is updated Successfully");

		return productResBean;
	}

	@PostMapping("/findAllProduct")
	public FindAllBean findAllCategory(@RequestBody ProductReqBean requestData) throws IllegalAccessException {

		String req_user_id = requestData.getReq_user_id();
		Users userReq = validateUser(req_user_id);
		List<Products> lstProducts = productService.findAllProducts();
		FindAllBean result = new FindAllBean();
		result.setFindAllData(lstProducts);
		return result;
	}

	@PostMapping("/deleteProduct")
	public ProductResBean deleteCategory(@RequestBody ProductReqBean requestData) throws IllegalAccessException {

		String req_user_id = requestData.getReq_user_id();
		Users userReq = validateUser(req_user_id);
		Products product = productService.findProductById(requestData.getProduct_id());

		if (product == null) {
			throw new IllegalArgumentException("Invalid Product");
		}
		Map<String, Object> fieldsToUpdate = new HashMap<>();
		fieldsToUpdate.put(Categories.Fields.status, false);
		fieldsToUpdate.put(BaseEntity.Fields.deleted, true);
		Products deletedProduct = productService.updateProduct(requestData.getProduct_id(), fieldsToUpdate,
				req_user_id);

		ProductResBean productResBean = new ProductResBean();
		productResBean.setMessage("Product is deleted Successfully");
		return productResBean;
	}

	@PostMapping("/activateProduct")
	public ProductResBean activateProduct(@RequestBody ProductReqBean requestData) throws IllegalAccessException {

		String req_user_id = requestData.getReq_user_id();
		Users userReq = validateUser(req_user_id);
		Products product = productService.findProductById(requestData.getProduct_id());

		if (product == null) {
			throw new IllegalArgumentException("Invalid Product");
		}
		Map<String, Object> fieldsToUpdate = new HashMap<>();
		fieldsToUpdate.put(Categories.Fields.status, true);
		fieldsToUpdate.put(BaseEntity.Fields.deleted, false);
		Products activatedProduct = productService.updateProduct(requestData.getProduct_id(), fieldsToUpdate,
				req_user_id);

		ProductResBean productResBean = new ProductResBean();
		productResBean.setMessage("Product is activated Successfully");
		return productResBean;
	}

	public Users validateUser(String userId) throws IllegalAccessException {
		Users user = userService.findById(userId);
		if (user == null) {
			throw new IllegalAccessException("Invalid in_user_id");
		}
		return user;
	}
}
