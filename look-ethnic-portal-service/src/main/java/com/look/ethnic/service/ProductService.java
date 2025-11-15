package com.look.ethnic.service;

import java.util.List;
import java.util.Map;

import com.look.ethnic.entity.Products;


public interface ProductService {

	public Products createProduct(Products products);

	public Products updateProduct(String id, Map<String, Object> fieldsToUpdate, String req_user_id);

	public List<Products> findAllProducts();

	public Products deleteProduct(String id);

	public Products findProductByCode(String product_code);

	public Products findProductById(String product_id);
}
