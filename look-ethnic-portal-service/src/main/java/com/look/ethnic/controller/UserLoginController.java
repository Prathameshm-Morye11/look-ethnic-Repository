package com.look.ethnic.controller;

import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.crypto.SecretKey;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.look.ethnic.bean.ForgotPasswordReqBean;
import com.look.ethnic.bean.UserAuthReqBean;
import com.look.ethnic.bean.UserAuthResBean;
import com.look.ethnic.bean.UserCreateReqBean;
import com.look.ethnic.bean.UserCreateResBean;
import com.look.ethnic.bean.UserLoginOtpBean;
import com.look.ethnic.bean.UserLoginOtpResBean;
import com.look.ethnic.bean.UserLoginReqBean;
import com.look.ethnic.entity.Attempt_Details;
import com.look.ethnic.entity.BaseEntity;
import com.look.ethnic.entity.Cart;
import com.look.ethnic.entity.Otp;
import com.look.ethnic.entity.User_Auth;
import com.look.ethnic.entity.Users;
import com.look.ethnic.entity.Vendor;
import com.look.ethnic.entity.Wholesaler;
import com.look.ethnic.entity.Wishlist;
import com.look.ethnic.enums.StatusType;
import com.look.ethnic.enums.UserType;
import com.look.ethnic.service.CartService;
import com.look.ethnic.service.OtpService;
import com.look.ethnic.service.UserAuthService;
import com.look.ethnic.service.UserService;
import com.look.ethnic.service.VendorService;
import com.look.ethnic.service.WholesalerService;
import com.look.ethnic.service.WishListService;
import com.look.ethnic.utils.GenerateCode;
import com.look.ethnic.utils.JwtGenerator;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@RestController
@RequestMapping("/UserLoginController")
public class UserLoginController {

	private static final Logger LOGGER = LoggerFactory.getLogger("UserLoginController");

	@Autowired
	private UserService userService;

	@Autowired
	private CartService cartService;

	@Autowired
	private WishListService wishListService;

	@Autowired
	private OtpService otpService;

	@Autowired
	private VendorService vendorService;

	@Autowired
	private WholesalerService wholesalerService;

	@Autowired
	private UserAuthService userAuthService;

	@Value("${default.user.role}")
	private String default_user_role;

	@Value("${default.vendor.role}")
	private String default_vendor_role;

	@Value("${default.wholesaler.role}")
	private String default_wholesaler_role;

	@Value("${maxAttempt}")
	private int maxAttempt;

	@Value("${validTimeDurationSec}")
	private int validTimeDurationSec;

	@Value("${jwt.token}")
	private String jwt_token;

	@PostMapping("/loginsendotp")
	public Users loginsendotp(@RequestBody UserLoginReqBean requestData) {

		String username = requestData.getUser_name();
		String password = requestData.getPassword();

		Users user = userService.findByFields(username);
		// TODO: Password Encryption & Decryption Login
		if ((user.getEmail_id().equals(username) || user.getMobile_number().equals(username)
				|| user.getCode().equals(username)) && user.getPassword().equals(password)) {

			String userId = user.getId();
			String mobile_no = user.getMobile_number();
			String email_id = user.getEmail_id();
			String user_code = user.getCode();
			String otp_type = "L";
			createOtp(userId, mobile_no, email_id, user_code, otp_type);
		} else {
			throw new IllegalArgumentException("Invalid credentials");
		}
		return user;
	}

	@PostMapping("/sendotp")
	public UserLoginOtpResBean sendotp(@RequestBody UserLoginReqBean requestData) {

		String username = requestData.getUser_name();

		Users user = userService.findByFields(username);
		// TODO: Password Encryption & Decryption Login
		if ((user.getEmail_id().equals(username) || user.getMobile_number().equals(username)
				|| user.getCode().equals(username))) {

			String userId = user.getId();
			String mobile_no = user.getMobile_number();
			String email_id = user.getEmail_id();
			String user_code = user.getCode();
			String otp_type = "L";
			createOtp(userId, mobile_no, email_id, user_code, otp_type);
		} else {
			throw new IllegalArgumentException("Invalid credentials");
		}

		UserLoginOtpResBean resBean = new UserLoginOtpResBean();
		resBean.setUser_name(user.getCode());
		resBean.setMessage("OTP Send Successfully");
		return resBean;
	}

	@PostMapping("/otpverify")
	public UserLoginOtpResBean otpverify(@RequestBody UserLoginOtpBean requestData) throws JsonProcessingException {

		String username = requestData.getUser_name();
		if (!StringUtils.hasText(username)) {
			throw new IllegalArgumentException("User name is mandatory");
		}

		UserLoginOtpResBean userLoginOtpResBean = null;
		Users user = userService.findByFields(username);
		if (user == null) {
			throw new IllegalArgumentException("Invalid User ID");
		}

		int enter_otp = requestData.getOtp();
		Otp otpDb = otpService.findOtpByUserId(username, enter_otp);

		LocalDateTime todayTime = LocalDateTime.now();
		if (otpDb != null) {
			if (otpDb.getExpiry_date().isBefore(todayTime)) {
				throw new IllegalArgumentException("Entered OTP is expired");
			}

			List<Attempt_Details> attempt_details = otpDb.getAttempt_details();
			if (attempt_details == null
					|| (attempt_details.size() > 0 && otpDb.getMax_attempt() >= attempt_details.size())) {
				LOGGER.info("OTP is correct and the time is not expired");
				this.updateInSignupOtpFlag(otpDb);
			} else {
				throw new IllegalArgumentException("You’ve reached the maximum otp attempts.");
			}

//			String token = JwtGenerator.generateToken(user.getCode());
			String token = generateToken(user.getCode());

			User_Auth user_auth = new User_Auth();
			user_auth.setUser_code(user.getCode());
			user_auth.setToken(token);
			User_Auth createdUserAuth = userAuthService.createAuth(user_auth);
			userLoginOtpResBean = new UserLoginOtpResBean();
			userLoginOtpResBean.setMessage("OTP varified Succesfully");

		} else {
			Otp otpDbObj = otpService.findOtpByUserId(username, enter_otp);
			if (otpDbObj != null) {
				List<Attempt_Details> attempt_details = otpDbObj.getAttempt_details();
				if (attempt_details != null && otpDbObj.getMax_attempt() <= attempt_details.size()) {
					LOGGER.info("You’ve reached the maximum otp attempts."); // reject
					throw new IllegalArgumentException("You’ve reached the maximum otp attempts.");
				}
				incrementInSignupOtpCount(otpDbObj, enter_otp);

				String token = JwtGenerator.generateToken(user.getCode());

				User_Auth user_auth = new User_Auth();
				user_auth.setUser_code(user.getCode());
				user_auth.setToken(token);
				try {
					User_Auth createdUserAuth = userAuthService.createAuth(user_auth);
				} catch (Exception e) {
					e.getMessage();
				}
				throw new IllegalArgumentException("Entered incorrect OTP. Verification failed. Please try again");
			} else {
				throw new IllegalArgumentException("Entered incorrect OTP. Verification failed. Please try again");
			}
		}
		return userLoginOtpResBean;
	}

	@PostMapping("/signup")
	public UserCreateResBean signup(@RequestBody UserCreateReqBean requestData) throws JsonProcessingException {

		if (requestData.getFirst_name() == null && requestData.getLast_name() == null

				&& requestData.getEmail_id() == null && requestData.getMobile_number() == null
				&& requestData.getPassword() == null) {

			throw new IllegalArgumentException("Username, Email Id, Mobile Number and Password are mandatory");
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
		Vendor vendor = null;
		Wholesaler wholesaler = null;
		if (requestData.getUser_type().equals(UserType.VENDOR)) {
			user.setUser_type(UserType.VENDOR); // Vendor User
			user.setRole(default_vendor_role);
			user.setStatus("I");
			vendor = createVendor(requestData);
			user.setVendor_id(vendor.getId());
		} else if (requestData.getUser_type().equals(UserType.WHOLESALER)) {
			user.setUser_type(UserType.WHOLESALER); // Wholesaler User
			user.setRole(default_wholesaler_role);
			user.setStatus("A");
			wholesaler = createWholesaler(requestData);
			user.setWholesaler_id(wholesaler.getId());
		} else {
			throw new IllegalAccessError("Invalid User Type");
		}
		user.setEmail_id(requestData.getEmail_id());
		user.setMobile_number(requestData.getMobile_number());
		user.setPassword_expiry_date(LocalDateTime.now().plusMonths(3));
		user.setChange_password(true);
		user.setCode(GenerateCode.generateCode(user));
		user.setAddress(requestData.getAddress());
		user.setCity(requestData.getCity());
		user.setState(requestData.getState());
		user.setPin_code(requestData.getPin_code());
		user.setCountry(requestData.getCountry());
		Users createUser = userService.createUser(user);
		Users updatedUser = null;
		if (createUser != null) {
			Map<String, Object> fieldsToUpdate = new HashMap<>();
			Cart cart = cartService.createCart(createUser.getId());
			fieldsToUpdate.put(Users.Fields.cart_id, cart.getId());
			Wishlist wishList = wishListService.createWishlist(createUser.getId());
			fieldsToUpdate.put(Users.Fields.wishlist_id, wishList.getId());
			fieldsToUpdate.put(BaseEntity.Fields.created_by, createUser.getId());
			fieldsToUpdate.put(BaseEntity.Fields.modified_by, createUser.getId());
			updatedUser = userService.updateUser(createUser.getId(), fieldsToUpdate, requestData.getReq_user_id());
			LOGGER.info("updatedUser:" + updatedUser);
		}

		UserCreateResBean userCreateResBean = null;
		if (createUser != null) {
			userCreateResBean = new UserCreateResBean();
			userCreateResBean.setUser_id(updatedUser.getId());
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
			if (requestData.getUser_type().equals(UserType.VENDOR)) {
				userCreateResBean.setVendor_code(vendor.getCode());
				userCreateResBean.setVendor_name(vendor.getName());
			} else if (requestData.getUser_type().equals(UserType.WHOLESALER)) {
				userCreateResBean.setWholesaler_code(wholesaler.getCode());
				userCreateResBean.setWholesaler_name(wholesaler.getName());
				String userId = createUser.getId();
				String mobile_no = createUser.getMobile_number();
				String email_id = createUser.getEmail_id();
				String user_code = createUser.getCode();
				String otp_type = "L";
				createOtp(userId, mobile_no, email_id, user_code, otp_type);
			}
			// TODO:OTP send logic

		} else {
			LOGGER.info("USERS is not created for: " + requestData.getFirst_name() + " " + requestData.getLast_name());
		}
		return userCreateResBean;
	}

	@PostMapping("/forgotPassword")
	public UserLoginOtpResBean forgotPassword(@RequestBody ForgotPasswordReqBean requestData)
			throws IllegalAccessException {

		Users user = validateUser(requestData.getUser_name());

		if (user.getStatus().equalsIgnoreCase("I")) {
			throw new IllegalAccessError("User is Inactive");
		}

		String new_password = requestData.getNew_password();
		String confirm_password = requestData.getConfirm_password();

		if (new_password.isEmpty() && confirm_password.isEmpty()) {
			throw new IllegalAccessError("New Password and Confirm Password are mandatory");
		} else if (new_password.equals(confirm_password)) {
			Map<String, Object> fieldsToUpdate = new HashMap<>();
			fieldsToUpdate.put(Users.Fields.password, confirm_password);
			fieldsToUpdate.put(Users.Fields.password_expiry_date, LocalDateTime.now().plusDays(90));
			userService.updateUser(user.getId(), fieldsToUpdate, user.getId());
		} else {
			throw new IllegalAccessError("Entered New Password and Confirm Password not match");
		}

		UserLoginOtpResBean userLoginOtpResBean = new UserLoginOtpResBean();
		userLoginOtpResBean.setMessage("Password changed Successfully");

		return userLoginOtpResBean;
	}

	@PostMapping("/logout")
	public UserAuthResBean logout(@RequestBody UserAuthReqBean requestData) {

		User_Auth userAuth = userAuthService.findAuthByUserCode(requestData.getUser_code());

		Users user = userService.findByCode(requestData.getUser_code());

		UserAuthResBean userAuthResBean = new UserAuthResBean();
		if (userAuth != null) {
			Map<String, Object> fieldsToUpdate = new HashMap<>();
			fieldsToUpdate.put(User_Auth.Fields.status, false);
			userAuthService.updateUserAuth(userAuth.getId(), fieldsToUpdate, user.getId());
			userAuthResBean.setMessage("User logout Successfully");
		} else {
			userAuthResBean.setMessage("Invalid Token");
		}
		return userAuthResBean;
	}

	@PostMapping("/loginresendotp")
	public UserLoginOtpResBean loginresendotp(@RequestBody UserLoginOtpBean requestData) {

		String username = requestData.getUser_name();

		Users user = userService.findByFields(username);
		if (user != null) {

			Otp otp = otpService.findOtp(username);
			if (otp != null) {
				if (otp.getResend_attempt() >= 5) {
					if (otp.getCreation_date().isAfter(LocalDateTime.now().minusHours(1))) {
						Map<String, Object> fieldsToUpdate = new HashMap<>();

						fieldsToUpdate.put(Users.Fields.status, "I");
						userService.updateUser(user.getId(), fieldsToUpdate, user.getId());
						throw new IllegalArgumentException(
								"You have reached the maximum resend attempt. Please try after sometime");
					}
				}
			}
		} else {
			throw new IllegalArgumentException("Invalid User");
		}

		if (user != null) {
			String userId = user.getId();
			String mobile_no = user.getMobile_number();
			String email_id = user.getEmail_id();
			String user_code = user.getCode();
			String otp_type = "R";
			createOtp(userId, mobile_no, email_id, user_code, otp_type);
		}

		UserLoginOtpResBean userLoginOtpResBean = new UserLoginOtpResBean();
		userLoginOtpResBean.setMessage("OTP Resend Successfully");

		return userLoginOtpResBean;
	}

	@PostMapping("/validateToken")
	public UserAuthResBean validateToken(@RequestBody UserAuthReqBean requestData) {

		String SECRET_KEY = jwt_token;

		SecretKey key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes(StandardCharsets.UTF_8));

		Claims claims = Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(requestData.getToken())
				.getBody();

		String user_code = claims.getSubject(); // Extract subject
		System.out.println("Username from token: " + user_code);

		UserAuthResBean userAuth = new UserAuthResBean();
		if (requestData.getUser_code().equals(user_code)) {
			userAuth.setMessage("Valid Token");
			userAuth.setStatus(true);
		} else {
			userAuth.setMessage("Invalid Token");
			userAuth.setStatus(true);
		}
		return userAuth;
	}

	private void createOtp(String userId, String mobile_no, String email_id, String user_code, String otp_type) {

		Otp otpentity = new Otp();
		int otp = Integer.parseInt(GenerateCode.generateFixedLengthRandomNumber(4));
		otpentity.setUser_id(userId);
		otpentity.setUser_code(user_code);
		otpentity.setMobile_no(mobile_no);
		otpentity.setEmail_id(email_id);
		otpentity.setOtp_type(otp_type);
		otpentity.set_verified(false);
		otpentity.setStatus(true);
		otpentity.setMax_attempt(maxAttempt);
		otpentity.setValid_time_duration(validTimeDurationSec);
		otpentity.setExpiry_date(LocalDateTime.now().plusSeconds(validTimeDurationSec));
		otpentity.setOtp(otp);
		otpService.createOtp(otpentity);

		// TODO: Send OTP on EMAIL and SMS

	}

	private void updateInSignupOtpFlag(Otp otpDb) {
		LOGGER.info("OTP varified update the is_verified flag");

		Map<String, Object> fieldsToUpdate = new HashMap<>();
		fieldsToUpdate.put(Otp.Fields.is_verified, true);
		fieldsToUpdate.put(Otp.Fields.verification_date, LocalDateTime.now());
		otpService.updateOtp(otpDb.getId(), fieldsToUpdate, otpDb.getId());
	}

	private void incrementInSignupOtpCount(Otp otpObj, int otp) throws JsonProcessingException {
		LOGGER.info("Entered OTP is not matched and maintain maximum otp attempts details");

		List<Attempt_Details> attempt_details = new ArrayList<>();
		if (otpObj.getAttempt_details() != null)
			attempt_details = otpObj.getAttempt_details();

		Map<String, Object> fieldsToUpdate = new HashMap<>();
		Attempt_Details attempt_detailsObj = new Attempt_Details();
		attempt_detailsObj.setIp_address(otpObj.getIp_address());
		attempt_detailsObj.setOtp(otp);
		attempt_detailsObj.setAttempt_date(LocalDateTime.now());
		attempt_details.add(attempt_detailsObj);

		fieldsToUpdate.put(Otp.Fields.attempt_details, attempt_details);
		this.otpService.updateOtp(otpObj.getId(), fieldsToUpdate, otpObj.getUser_id());
	}

	public Users validateUser(String username) throws IllegalAccessException {

		Users user = userService.findByCode(username);
		if (user == null) {
			throw new IllegalAccessException("Invalid in_user_id");
		}

		return user;
	}

	public Vendor createVendor(UserCreateReqBean requestData) throws JsonProcessingException {
		Vendor vendor = new Vendor();
		vendor.setAddress(requestData.getAddress());
		vendor.setCity(requestData.getCity());
		vendor.setCountry(requestData.getCountry());
		vendor.setName(requestData.getVendor_name());
		vendor.setCode(GenerateCode.generateVendorCode(vendor));
		vendor.setStatus(StatusType.PENDING);
		vendor.setPricing(requestData.getPricing());
		return vendorService.createVendor(vendor);
	}

	public Wholesaler createWholesaler(UserCreateReqBean requestData) throws JsonProcessingException {

		Wholesaler wholesaler = new Wholesaler();
		wholesaler.setAddress(requestData.getAddress());
		wholesaler.setCity(requestData.getCity());
		wholesaler.setCountry(requestData.getCountry());
		wholesaler.setName(requestData.getWhosaler_name());
		wholesaler.setCode(GenerateCode.generateWholesalerCode(wholesaler));
		wholesaler.setStatus(StatusType.PENDING);
		return wholesalerService.createWholesaler(wholesaler);
	}

	public String generateToken(String usercode) {

		long expirationTime = 1000 * 60 * 60; // 1 hour
		Date now = new Date();
		Date expirationDate = new Date(now.getTime() + expirationTime);

		String SECRET_KEY = jwt_token;

		SecretKey key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes(StandardCharsets.UTF_8));

		String token = Jwts.builder().setSubject(usercode).setIssuedAt(now).setExpiration(expirationDate)
				.signWith(key, SignatureAlgorithm.HS256).compact();

		return token;

	}

}
