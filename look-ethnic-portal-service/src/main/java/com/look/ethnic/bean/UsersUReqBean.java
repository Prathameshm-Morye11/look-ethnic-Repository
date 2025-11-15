package com.look.ethnic.bean;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class UsersUReqBean {

	private String req_user_id;
	private String in_user_id;
	private String first_name;
	private String last_name;
	private String mobile_no;
	private String email_id;
	private String role_id;
	private String address;
	private String city;
	private String state;
	private String pin_code;
	private String country;
}
