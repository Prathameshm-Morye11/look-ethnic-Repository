package com.look.ethnic.bean;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString(callSuper = true)
public class UserCreateReqBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 4767255942100279671L;

	private String req_user_id;
	private String first_name;
	private String last_name;
	private String password;
	private String user_type_id;
	private String email_id;
	private String mobile_number;
	private String address;
	private String city;
	private String state;
	private String pin_code;
	private String country;
}
