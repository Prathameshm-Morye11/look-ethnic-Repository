package com.look.ethnic.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.look.ethnic.bean.FindAllProductTrackingResBean;
import com.look.ethnic.bean.ProductTrackingReqBean;
import com.look.ethnic.bean.ProductTrackingResBean;
import com.look.ethnic.entity.Product_Tracking;
import com.look.ethnic.entity.Users;
import com.look.ethnic.enums.TRACKING_STATUS;
import com.look.ethnic.service.Product_TrackingService;
import com.look.ethnic.service.UserService;

@RestController
@RequestMapping("/ProductTrackingController")
public class ProductTrackingController {

	@Autowired
	private UserService userService;

	@Autowired
	private Product_TrackingService product_TrackingService;

	@PostMapping("/createOrder")
	public ProductTrackingResBean createOrder(@RequestBody ProductTrackingReqBean requestData)
			throws IllegalAccessException {

		String req_user_id = requestData.getReq_user_id();
		Users userReq = validateUser(req_user_id);

		Product_Tracking product_tracking = new Product_Tracking();
		product_tracking.setUser_id(req_user_id);
		product_tracking.setUser_code(requestData.getUser_code());
		product_tracking.setProduct_code(requestData.getProduct_code());
		product_tracking.setProduct_name(requestData.getProduct_name());
		product_tracking.setNet_amount(requestData.getNet_amount());

		List<TRACKING_STATUS> tracking_STATUS = new ArrayList<>();
		tracking_STATUS.add(TRACKING_STATUS.ORDER_CONFIRMED);
		product_tracking.setTracking_status(tracking_STATUS);

		Product_Tracking createProduct_Tracking = product_TrackingService.createProduct_Tracking(product_tracking);

		ProductTrackingResBean productTrackingResBean = new ProductTrackingResBean();
		productTrackingResBean.setMessage("Order Placed Successfully");

		return productTrackingResBean;
	}

	@PostMapping("/updateOrder")
	public ProductTrackingResBean updateOrder(@RequestBody ProductTrackingReqBean requestData)
			throws IllegalAccessException {

		String req_user_id = requestData.getReq_user_id();
		Users userReq = validateUser(req_user_id);

		String productTrackingId = requestData.getProduct_tracking_id();
		String update_Tracking_status = requestData.getChange_tracking_status();

		Product_Tracking productTracking = product_TrackingService.findProduct_TrackingById(productTrackingId);

		if (productTracking != null) {

			List<TRACKING_STATUS> trackingStatus = productTracking.getTracking_status();

			if (trackingStatus != null) {
				TRACKING_STATUS currentStatus = trackingStatus.get(trackingStatus.size() - 1);

				if (currentStatus.equals(TRACKING_STATUS.ORDER_CONFIRMED)) {
					if (!update_Tracking_status.equals(TRACKING_STATUS.SHIPPED.toString())) {
						throw new IllegalArgumentException("Invalid Status");
					}
				} else if (currentStatus.equals(TRACKING_STATUS.SHIPPED)) {
					if (!update_Tracking_status.equals(TRACKING_STATUS.OUT_FOR_DELIVERY.toString())) {
						throw new IllegalArgumentException("Invalid Status");
					}
				} else if (currentStatus.equals(TRACKING_STATUS.OUT_FOR_DELIVERY)) {
					if (!update_Tracking_status.equals(TRACKING_STATUS.DELIVERED.toString())) {
						throw new IllegalArgumentException("Invalid Status");
					}
				} else {
					throw new IllegalArgumentException("Invalid Status");
				}

				Map<String, Object> fieldsToUpdate = new HashMap<>();
				trackingStatus.add(TRACKING_STATUS.valueOf(update_Tracking_status));
				fieldsToUpdate.put(Product_Tracking.Fields.tracking_status, trackingStatus);
				product_TrackingService.updateProduct_Tracking(productTrackingId, fieldsToUpdate, req_user_id);

				ProductTrackingResBean productTrackingResBean = new ProductTrackingResBean();
				productTrackingResBean.setMessage("Order updated Successfully");

				return productTrackingResBean;

			} else {
				throw new IllegalArgumentException("Data not found");
			}
		} else {
			throw new IllegalArgumentException("Invalid Product Tracking Id");
		}
	}

	@PostMapping("/findProductTrackingById")
	public ProductTrackingResBean findProductTrackingById(@RequestBody ProductTrackingReqBean requestData)
			throws IllegalAccessException {

		String req_user_id = requestData.getReq_user_id();
		Users userReq = validateUser(req_user_id);

		String productTrackingId = requestData.getProduct_tracking_id();

		Product_Tracking productTracking = product_TrackingService.findProduct_TrackingById(productTrackingId);

		if (productTracking != null) {
			ProductTrackingResBean productTrackingResBean = new ProductTrackingResBean();
			productTrackingResBean.setUser_id(req_user_id);
			productTrackingResBean.setProduct_name(productTracking.getProduct_name());
			productTrackingResBean.setProduct_code(productTracking.getProduct_code());
			productTrackingResBean.setStatus(productTracking.getStatus());
			productTrackingResBean.setTracking_status(productTracking.getTracking_status());
			productTrackingResBean.setNet_amount(productTracking.getNet_amount());
			return productTrackingResBean;
		} else {
			throw new IllegalArgumentException("Invalid Product Tracking Id");
		}
	}

	@PostMapping("/findProductTrackingForUser")
	public FindAllProductTrackingResBean findProductTrackingForUser(@RequestBody ProductTrackingReqBean requestData)
			throws IllegalAccessException {

		String req_user_id = requestData.getReq_user_id();
		Users userReq = validateUser(req_user_id);

		List<Product_Tracking> listproductTracking = product_TrackingService.findAllProduct_Tracking(req_user_id);

		List<ProductTrackingResBean> listProductTrackingRes = new ArrayList<>();
		FindAllProductTrackingResBean findAllProductTrackingResBean = new FindAllProductTrackingResBean();
		if (!CollectionUtils.isEmpty(listproductTracking)) {
			for (Product_Tracking productTracking : listproductTracking) {
				ProductTrackingResBean productTrackingResBean = new ProductTrackingResBean();
				productTrackingResBean.setUser_id(req_user_id);
				productTrackingResBean.setProduct_name(productTracking.getProduct_name());
				productTrackingResBean.setProduct_code(productTracking.getProduct_code());
				productTrackingResBean.setStatus(productTracking.getStatus());
				productTrackingResBean.setTracking_status(productTracking.getTracking_status());
				productTrackingResBean.setNet_amount(productTracking.getNet_amount());
				listProductTrackingRes.add(productTrackingResBean);
			}
			findAllProductTrackingResBean.setProductTrackingResBean(listProductTrackingRes);
			findAllProductTrackingResBean.setMessage("Data Fetch Successfully");
		} else {
			findAllProductTrackingResBean.setProductTrackingResBean(listProductTrackingRes);
			findAllProductTrackingResBean.setMessage("No Data Found");
		}
		return findAllProductTrackingResBean;
	}

	public Users validateUser(String userId) throws IllegalAccessException {
		Users user = userService.findById(userId);
		if (user == null) {
			throw new IllegalAccessException("Invalid in_user_id");
		}
		return user;
	}

}
