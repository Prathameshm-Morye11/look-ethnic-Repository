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
@ToString
public class ForgotPasswordReqBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -3173597102686903116L;
	private String user_name;
	private String new_password;
	private String confirm_password;
}
