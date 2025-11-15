package com.look.ethnic.bean;

import java.io.Serializable;

import com.look.ethnic.enums.UserType;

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
public class UsersUResBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 5271142962253752397L;
	private String first_name;
	private String last_name;
	private UserType user_type;
	private String email_id;
	private String mobile_number;
	private String status;
	private String code;
	private String role;
	private String cart_id;
	private String wishlist_id;
	private String address;
	private String city;
	private String state;
	private String pin_code;
	private String country;
}
