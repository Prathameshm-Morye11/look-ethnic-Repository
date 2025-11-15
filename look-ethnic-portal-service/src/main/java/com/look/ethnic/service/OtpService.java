package com.look.ethnic.service;

import java.util.Map;

import com.look.ethnic.entity.Otp;

public interface OtpService {

	public Otp createOtp(Otp otp);

	public Otp findOtp(String username);

	public Otp updateOtp(String otpId, Map<String, Object> fieldsToUpdate, String req_user_id);

	public Otp findOtpByUserId(String username, int otp);
}
