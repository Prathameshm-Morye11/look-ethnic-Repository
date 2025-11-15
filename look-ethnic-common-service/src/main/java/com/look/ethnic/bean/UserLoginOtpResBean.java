package com.look.ethnic.bean;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldNameConstants;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldNameConstants
public class UserLoginOtpResBean {

	private String user_name;
//	private int otp;
//	private String email_id;
//	private String mobile_no;
	private String message;
}
