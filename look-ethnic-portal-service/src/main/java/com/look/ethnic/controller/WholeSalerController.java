package com.look.ethnic.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.look.ethnic.bean.ProductResBean;
import com.look.ethnic.bean.WholeSalerReqBean;
import com.look.ethnic.entity.Users;
import com.look.ethnic.entity.Whole_Saler_Bargaining;
import com.look.ethnic.enums.StatusType;
import com.look.ethnic.service.UserService;
import com.look.ethnic.service.WholesalerService;

@RestController
@RequestMapping("/ProductController")
public class WholeSalerController {

	@Autowired
	private WholesalerService wholesalerService;

	@Autowired
	private UserService userService;

	@PostMapping("/productBargaining")
	public ProductResBean createProductBargaining(@RequestBody WholeSalerReqBean requestData)
			throws IllegalAccessException {
		String req_user_id = requestData.getReq_user_id();
		Users userReq = validateUser(req_user_id);

		Whole_Saler_Bargaining whole_Saler_bargaing = new Whole_Saler_Bargaining();
		whole_Saler_bargaing.setCategory_code(requestData.getCategory_code());
		whole_Saler_bargaing.setSub_category_code(requestData.getSub_category_code());
		whole_Saler_bargaing.setCategory_id(requestData.getCategory_id());
		whole_Saler_bargaing.setSub_category_id(requestData.getSub_category_id());
		whole_Saler_bargaing.setProduct_name(requestData.getProduct_name());
		whole_Saler_bargaing.setProduct_image(requestData.getProduct_image());
		whole_Saler_bargaing.setGross_amount(requestData.getGross_amount());
		whole_Saler_bargaing.setDiscount(requestData.getDiscount());
		whole_Saler_bargaing.setNet_amount(requestData.getNet_amount());
		whole_Saler_bargaing.setQuantity(requestData.getQuantity());
		whole_Saler_bargaing.setStatus(StatusType.PENDING);

		return null;
	}

	public Users validateUser(String userId) throws IllegalAccessException {
		Users user = userService.findById(userId);
		if (user == null) {
			throw new IllegalAccessException("Invalid in_user_id");
		}
		return user;
	}

}
