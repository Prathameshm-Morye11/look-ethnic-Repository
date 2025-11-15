package com.look.ethnic.controller;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.look.ethnic.bean.UserFindAllBean;
import com.look.ethnic.bean.VendorFindAllBean;
import com.look.ethnic.bean.VendorReqBean;
import com.look.ethnic.bean.VendorResBean;
import com.look.ethnic.entity.Otp;
import com.look.ethnic.entity.Users;
import com.look.ethnic.entity.Vendor;
import com.look.ethnic.enums.StatusType;
import com.look.ethnic.enums.UserType;
import com.look.ethnic.service.OtpService;
import com.look.ethnic.service.UserService;
import com.look.ethnic.service.VendorService;
import com.look.ethnic.utils.GenerateCode;

@RestController
@RequestMapping("/VendorController")
public class VendorController {

	@Autowired
	private UserService userService;

	@Autowired
	private VendorService vendorService;

	@Autowired
	private OtpService otpService;

	@Value("${maxAttempt}")
	private int maxAttempt;

	@Value("${validTimeDurationSec}")
	private int validTimeDurationSec;

	@PostMapping("/approveRejectVendor")
	public VendorResBean approveRejectVendor(@RequestBody VendorReqBean requestData) throws IllegalAccessException {

		Users req_user = validateUser(requestData.getReq_user_id());

		if (req_user.getUser_type().equals(UserType.ADMIN)) {
			Map<String, Object> fieldsToUpdate = new HashMap<>();
			Vendor vendor = vendorService.findById(requestData.getVendor_id());
			if (vendor != null) {
				if (requestData.getStatus().equals(StatusType.APPROVED)) {
					fieldsToUpdate.put(Vendor.Fields.status, StatusType.APPROVED);
				} else if (requestData.getStatus().equals(StatusType.REJECTED)) {
					fieldsToUpdate.put(Vendor.Fields.status, StatusType.REJECTED);
				} else {
					throw new IllegalArgumentException("Invalid Vendor");
				}
				vendorService.updateVendor(vendor.getId(), fieldsToUpdate, req_user.getId());
			} else {
				throw new IllegalArgumentException("Invalid Vendor");
			}
		} else {
			throw new IllegalArgumentException("Only Admin can approve the Vendor");
		}

		VendorResBean vrb = new VendorResBean();
		if (requestData.getStatus().equals(StatusType.APPROVED)) {

			UserFindAllBean ufb = new UserFindAllBean();
			ufb.setVendor_id(requestData.getVendor_id());
			Users user = userService.findOne(ufb);
			String userId = user.getId();
			String mobile_no = user.getMobile_number();
			String email_id = user.getEmail_id();
			String user_code = user.getCode();
			String otp_type = "L";
			createOtp(userId, mobile_no, email_id, user_code, otp_type);
			// TODO: Send credentials to user after Vendor is APPROVED
			vrb.setMessage("vendor is approved successfully");
		} else {
			vrb.setMessage("vendor is rejected successfully");
		}
		return vrb;
	}

	@PostMapping("/updateVendor")
	public VendorResBean updateVendor(@RequestBody VendorReqBean requestData) throws IllegalAccessException {

		Users req_user = validateUser(requestData.getReq_user_id());
		Map<String, Object> fieldsToUpdate = new HashMap<>();

		if (requestData.getName() != null) {
			fieldsToUpdate.put(Vendor.Fields.name, requestData.getName());
		}
		if (requestData.getAddress() != null) {
			fieldsToUpdate.put(Vendor.Fields.address, requestData.getAddress());
		}
		if (requestData.getCity() != null) {
			fieldsToUpdate.put(Vendor.Fields.city, requestData.getCity());
		}
		if (requestData.getState() != null) {
			fieldsToUpdate.put(Vendor.Fields.state, requestData.getState());
		}
		if (requestData.getPin_code() != null) {
			fieldsToUpdate.put(Vendor.Fields.pin_code, requestData.getPin_code());
		}
		if (requestData.getCountry() != null) {
			fieldsToUpdate.put(Vendor.Fields.country, requestData.getCountry());
		}

		Vendor vendor = vendorService.updateVendor(requestData.getVendor_id(), fieldsToUpdate, req_user.getId());

		VendorResBean vrb = new VendorResBean();
		vrb.setCode(vendor.getCode());
		vrb.setAddress(vendor.getAddress());
		vrb.setCity(vendor.getCity());
		vrb.setCountry(vendor.getCountry());
		vrb.setName(vendor.getName());
		vrb.setPin_code(vendor.getPin_code());
		vrb.setState(vendor.getState());
		return vrb;
	}

	@PostMapping("/findAllVendor")
	public List<Vendor> findAllVendor(@RequestBody VendorReqBean requestData) throws IllegalAccessException {

		Users req_user = validateUser(requestData.getReq_user_id());

		VendorFindAllBean vfb = new VendorFindAllBean();
		vfb.setVendor_code(requestData.getVendor_code());
		vfb.setFrom_date(requestData.getFrom_date());
		vfb.setTo_date(requestData.getTo_date());

		List<Vendor> lstVendors = vendorService.findAllVendor(vfb);

		return lstVendors;

	}

	public Users validateUser(String username) throws IllegalAccessException {

		Users user = userService.findByCode(username);
		if (user == null) {
			throw new IllegalAccessException("Invalid in_user_id");
		}

		return user;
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

}
