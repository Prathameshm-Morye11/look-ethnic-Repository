package com.look.ethnic.utils;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.look.ethnic.entity.Users;
import com.look.ethnic.entity.Vendor;
import com.look.ethnic.entity.Wholesaler;
import com.look.ethnic.service.UserService;
import com.look.ethnic.service.VendorService;
import com.look.ethnic.service.WholesalerService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class GenerateCode {

	private static final Logger LOGGER = LoggerFactory.getLogger("GenerateCode");

	private static UserService userService;

	private static VendorService vendorService;

	private static WholesalerService wholesalerService;

	public GenerateCode(final UserService userService, final VendorService vendorService,
			final WholesalerService wholesalerService) {
		GenerateCode.userService = userService;
		GenerateCode.vendorService = vendorService;
		GenerateCode.wholesalerService = wholesalerService;
	}

	public static String generateCode(Users user) throws JsonProcessingException {

		if (user.getCode() == null) {

			String fullName = user.getFirst_name() + user.getLast_name();
			String fullNameSubStr_5 = fullName.length() > 5 ? fullName.substring(0, 5) : fullName;
			String uniquePass = StringUtils.deleteWhitespace(fullNameSubStr_5) + generateFixedLengthRandomNumber(3);
			for (int i = 0; i < 10; i++) {
				Users users = null;
				users = userService.findByCode(uniquePass);
				if (users == null) {
					break;
				}
				uniquePass = StringUtils.deleteWhitespace(fullNameSubStr_5) + generateFixedLengthRandomNumber(3);
			}
			user.setCode(uniquePass);
		}
		return user.getCode();
	}

	public static String generateVendorCode(Vendor vendor) throws JsonProcessingException {

		if (vendor.getCode() == null) {

			String fullName = vendor.getName();
			String fullNameSubStr_5 = fullName.length() > 5 ? fullName.substring(0, 5) : fullName;
			String uniquePass = StringUtils.deleteWhitespace(fullNameSubStr_5) + generateFixedLengthRandomNumber(3);
			for (int i = 0; i < 10; i++) {
				Vendor vendors = null;
				vendors = vendorService.findByCode(uniquePass);
				if (vendors == null) {
					break;
				}
				uniquePass = StringUtils.deleteWhitespace(fullNameSubStr_5) + generateFixedLengthRandomNumber(3);
			}
			vendor.setCode(uniquePass);
		}
		return vendor.getCode();
	}

	public static String generateWholesalerCode(Wholesaler wholesaler) throws JsonProcessingException {

		if (wholesaler.getCode() == null) {

			String fullName = wholesaler.getName();
			String fullNameSubStr_5 = fullName.length() > 5 ? fullName.substring(0, 5) : fullName;
			String uniquePass = StringUtils.deleteWhitespace(fullNameSubStr_5) + generateFixedLengthRandomNumber(3);
			for (int i = 0; i < 10; i++) {
				Wholesaler wholesalers = null;
				wholesalers = wholesalerService.findByCode(uniquePass);
				if (wholesalers == null) {
					break;
				}
				uniquePass = StringUtils.deleteWhitespace(fullNameSubStr_5) + generateFixedLengthRandomNumber(3);
			}
			wholesaler.setCode(uniquePass);
		}
		return wholesaler.getCode();
	}

	public static String generateFixedLengthRandomNumber(long length) {
		if (length > 18) {
			throw new IllegalStateException("To many digits");
		}
		long tLen = (long) Math.pow(10, length - 1) * 9;
		long number = (long) (Math.random() * tLen) + (long) Math.pow(10, length - 1) * 1;

		String randomNumber = number + "";
		if (randomNumber.length() != length) {
			throw new IllegalStateException("The random number '" + randomNumber + "' is not '" + length + "' digits");
		}
		return randomNumber;
	}
}
