package com.look.ethnic.service;

import java.util.List;
import java.util.Map;

import com.look.ethnic.entity.Product_Tracking;

public interface Product_TrackingService {

	public Product_Tracking createProduct_Tracking(Product_Tracking product_tracking);

	public Product_Tracking updateProduct_Tracking(String id, Map<String, Object> fieldsToUpdate, String req_user_id);

	public List<Product_Tracking> findAllProduct_Tracking(String User_id);

	public Product_Tracking findProduct_TrackingById(String product_tracking_id);
}
