package com.look.ethnic.bean;

import java.io.Serializable;
import java.time.LocalDateTime;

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
@ToString(callSuper = true)
public class UserCreateResBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -378007230337861937L;
	private String user_id;
	private String first_name;
	private String last_name;
	private String password;
	private UserType user_type;
	private String email_id;
	private String mobile_number;
	private LocalDateTime password_expiry_date;
	private boolean change_password;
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
	private String vendor_code;
	private String vendor_name;
	private String wholesaler_code;
	private String wholesaler_name;
}
