package com.look.ethnic.controller;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.look.ethnic.bean.FindAllBean;
import com.look.ethnic.bean.UserBUReqBean;
import com.look.ethnic.bean.UserBUResBean;
import com.look.ethnic.bean.UserCreateReqBean;
import com.look.ethnic.bean.UserCreateResBean;
import com.look.ethnic.bean.UserFindAllBean;
import com.look.ethnic.bean.UsersUReqBean;
import com.look.ethnic.bean.UsersUResBean;
import com.look.ethnic.entity.Cart;
import com.look.ethnic.entity.Users;
import com.look.ethnic.entity.Wishlist;
import com.look.ethnic.enums.UserType;
import com.look.ethnic.service.CartService;
import com.look.ethnic.service.UserService;
import com.look.ethnic.service.WishListService;
import com.look.ethnic.utils.GenerateCode;

@RestController
@RequestMapping("/usercontroller")
public class UserController {

	private static final Logger LOGGER = LoggerFactory.getLogger("usercontroller");

	@Autowired
	private UserService userService;

	@Autowired
	private CartService cartService;

	@Autowired
	private WishListService wishListService;

	@Value("${default.admin.role}")
	private String default_admin_role;

	@Value("${default.user.role}")
	private String default_user_role;
	
	@Value("${default.vendor.role}")
	private String default_vendor_role;
	
	@Value("${default.wholesaler.role}")
	private String default_wholesaler_role;

	@PostMapping("/createUser")
	public UserCreateResBean creatUser(@RequestBody UserCreateReqBean requestData)
			throws JsonProcessingException, IllegalAccessException {

		Users req_user = validateUser(requestData.getReq_user_id());

		if (requestData.getFirst_name() == null && requestData.getLast_name() == null

				&& requestData.getEmail_id() == null && requestData.getMobile_number() == null) {

			throw new IllegalArgumentException("Name, Email Id and Mobile Number are mandatory");
		}

		Users userByEmailId = userService.findByFields(requestData.getEmail_id());

		if (userByEmailId != null) {
			throw new IllegalArgumentException("Email Id is already exist. Please try with different Email Id");
		}

		Users userByMobileNo = userService.findByFields(requestData.getMobile_number());

		if (userByMobileNo != null) {
			throw new IllegalArgumentException(
					"Mobile Number is already exist. Please try with different Mobile Number");
		}

		Users user = new Users();
		user.setFirst_name(requestData.getFirst_name());
		user.setLast_name(requestData.getLast_name());
		user.setPassword(requestData.getPassword());
		user.setUser_type(requestData.getUser_type());
		user.setEmail_id(requestData.getEmail_id());
		user.setMobile_number(requestData.getMobile_number());
		user.setPassword_expiry_date(LocalDateTime.now().plusMonths(3));
		user.setChange_password(true);
		user.setStatus("A");
		user.setCode(GenerateCode.generateCode(user));
		if (user.getUser_type().equals(UserType.ADMIN)) { // For Admin User
			user.setRole(default_admin_role);
		} else if (user.getUser_type().equals(UserType.VENDOR)) { // For Cutomers User
			user.setRole(default_vendor_role);
		} else if (user.getUser_type().equals(UserType.WHOLESALER)) {
			user.setRole(default_wholesaler_role);
		}
		user.setAddress(requestData.getAddress());
		user.setCity(requestData.getCity());
		user.setState(requestData.getState());
		user.setPin_code(requestData.getPin_code());
		user.setCountry(requestData.getCountry());
		user.setCreated_by(requestData.getReq_user_id());
		user.setModified_by(requestData.getReq_user_id());
		Users createUser = userService.createUser(user);
		Users updatedUser = null;
		if (createUser != null) {
			Map<String, Object> fieldsToUpdate = new HashMap<>();
			Cart cart = cartService.createCart(createUser.getId());
			fieldsToUpdate.put(Users.Fields.cart_id, cart.getId());
			Wishlist wishList = wishListService.createWishlist(createUser.getId());
			fieldsToUpdate.put(Users.Fields.wishlist_id, wishList.getId());
			updatedUser = userService.updateUser(createUser.getId(), fieldsToUpdate, requestData.getReq_user_id());
			System.out.println("updatedUser" + updatedUser);
		}
		UserCreateResBean userCreateResBean = null;
		if (createUser != null) {
			userCreateResBean = new UserCreateResBean();
			userCreateResBean.setFirst_name(updatedUser.getFirst_name());
			userCreateResBean.setLast_name(updatedUser.getLast_name());
			userCreateResBean.setPassword(updatedUser.getPassword());
			userCreateResBean.setUser_type(updatedUser.getUser_type());
			userCreateResBean.setEmail_id(updatedUser.getEmail_id());
			userCreateResBean.setMobile_number(updatedUser.getMobile_number());
			userCreateResBean.setPassword_expiry_date(updatedUser.getPassword_expiry_date());
			userCreateResBean.setChange_password(updatedUser.isChange_password());
			userCreateResBean.setStatus(updatedUser.getStatus());
			userCreateResBean.setCode(updatedUser.getCode());
			userCreateResBean.setRole(updatedUser.getRole());
			userCreateResBean.setCart_id(updatedUser.getCart_id());
			userCreateResBean.setWishlist_id(updatedUser.getWishlist_id());
			userCreateResBean.setAddress(updatedUser.getAddress());
			userCreateResBean.setCity(updatedUser.getCity());
			userCreateResBean.setState(updatedUser.getState());
			userCreateResBean.setPin_code(updatedUser.getPin_code());
			userCreateResBean.setCountry(updatedUser.getCountry());
			userCreateResBean.setUser_id(updatedUser.getCode());
		} else {
			LOGGER.info("USERS is not created for: " + requestData.getFirst_name() + " " + requestData.getLast_name());
		}
		return userCreateResBean;
	}

	@PostMapping("/findUsersByFilter")
	public FindAllBean findByFilter(@RequestBody UserFindAllBean requestData) throws IllegalAccessException {

		Users req_user = validateUser(requestData.getReq_user_id());
		List<Users> lstUsers = userService.findAllUsersByFilter(requestData);

		FindAllBean result = new FindAllBean();
		if (!CollectionUtils.isEmpty(lstUsers)) {
			boolean isRecent = false;
			if (requestData.getFrom_date() == null && requestData.getTo_date() == null) {
				isRecent = true;
			}
			if (isRecent || (requestData.getPage() == 0 && CollectionUtils.isEmpty(lstUsers))) {
				result.setFindAllCount(0);
				result.setFindAllData(lstUsers);
			} else {
				result.setFindAllCount(lstUsers.size());
				result.setFindAllData(lstUsers);
			}
		} else {
			LOGGER.info("Data not found");
		}
		return result;
	}

	@PostMapping("/blockUser")
	public UserBUResBean blockUser(@RequestBody UserBUReqBean requestData) throws IllegalAccessException {

		Users req_user = validateUser(requestData.getReq_user_id());
		Users user = validateUser(requestData.getIn_user_id());
		Map<String, Object> fieldsToUpdate = new HashMap<>();
		fieldsToUpdate.put(Users.Fields.status, "B");
		userService.updateUser(user.getId(), fieldsToUpdate, requestData.getReq_user_id());
		UserBUResBean userBUResBean = new UserBUResBean();
		userBUResBean.setMessage("User" + " " + user.getFirst_name() + " is Blocked");
		return userBUResBean;
	}

	@PostMapping("/unblockUser")
	public UserBUResBean unblockUser(@RequestBody UserBUReqBean requestData) throws IllegalAccessException {

		Users req_user = validateUser(requestData.getReq_user_id());
		Users user = validateUser(requestData.getIn_user_id());
		Map<String, Object> fieldsToUpdate = new HashMap<>();
		fieldsToUpdate.put(Users.Fields.status, "A");
		userService.updateUser(user.getId(), fieldsToUpdate, requestData.getReq_user_id());
		UserBUResBean userBUResBean = new UserBUResBean();
		userBUResBean.setMessage("User" + " " + user.getFirst_name() + " is Unblocked");
		return userBUResBean;
	}

	@PostMapping("/updateUser")
	public UsersUResBean updateUser(@RequestBody UsersUReqBean requestData) throws IllegalAccessException {

		Users req_user = validateUser(requestData.getReq_user_id());
		Users user = validateUser(requestData.getIn_user_id());
		Map<String, Object> fieldsToUpdate = new HashMap<>();
		if (requestData.getFirst_name() != null) {
			fieldsToUpdate.put(Users.Fields.first_name, requestData.getFirst_name());
		}
		if (requestData.getLast_name() != null) {
			fieldsToUpdate.put(Users.Fields.last_name, requestData.getLast_name());
		}
		if (requestData.getMobile_no() != null) {
			fieldsToUpdate.put(Users.Fields.mobile_number, requestData.getMobile_no());
		}
		if (requestData.getEmail_id() != null) {
			fieldsToUpdate.put(Users.Fields.email_id, requestData.getEmail_id());
		}
		if (requestData.getAddress() != null) {
			fieldsToUpdate.put(Users.Fields.address, requestData.getAddress());
		}
		if (requestData.getCity() != null) {
			fieldsToUpdate.put(Users.Fields.last_name, requestData.getLast_name());
		}
		if (requestData.getState() != null) {
			fieldsToUpdate.put(Users.Fields.state, requestData.getState());
		}
		if (requestData.getPin_code() != null) {
			fieldsToUpdate.put(Users.Fields.pin_code, requestData.getPin_code());
		}
		if (requestData.getCountry() != null) {
			fieldsToUpdate.put(Users.Fields.country, requestData.getCountry());
		}

		Users updatedUser = userService.updateUser(user.getId(), fieldsToUpdate, requestData.getReq_user_id());

		UsersUResBean usersUResBean = new UsersUResBean();
		if (updatedUser != null) {
			usersUResBean.setFirst_name(updatedUser.getFirst_name());
			usersUResBean.setLast_name(updatedUser.getLast_name());
			usersUResBean.setUser_type(updatedUser.getUser_type());
			usersUResBean.setEmail_id(updatedUser.getEmail_id());
			usersUResBean.setMobile_number(updatedUser.getMobile_number());
			usersUResBean.setStatus(updatedUser.getStatus());
			usersUResBean.setCode(updatedUser.getCode());
			usersUResBean.setRole(updatedUser.getRole());
			usersUResBean.setCart_id(updatedUser.getCart_id());
			usersUResBean.setWishlist_id(updatedUser.getWishlist_id());
			usersUResBean.setAddress(updatedUser.getAddress());
			usersUResBean.setCity(updatedUser.getCity());
			usersUResBean.setState(updatedUser.getState());
			usersUResBean.setPin_code(updatedUser.getPin_code());
			usersUResBean.setCountry(updatedUser.getCountry());
		}

		return usersUResBean;
	}

	public Users validateUser(String userId) throws IllegalAccessException {

		Users user = userService.findById(userId);
		if (user == null) {
			throw new IllegalAccessException("Invalid in_user_id");
		}

		return user;
	}

}
