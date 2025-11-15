package com.look.ethnic.entity;

import java.time.LocalDateTime;

import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldNameConstants;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "USERS")
@FieldNameConstants
public class Users extends BaseEntity {

	private String first_name;
	private String last_name;
	private String password;
	private String user_type_id;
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
}
