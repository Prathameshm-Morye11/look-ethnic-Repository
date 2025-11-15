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
@ToString(callSuper = true)
public class UserFindAllBean extends FindAllBase {

	/**
	 * 
	 */
	private static final long serialVersionUID = -5542580284878091925L;
	private String name;
	private String email_id;
	private String mobile_number;
	private String status;
	private String user_type;
	private String vendor_id;
	private String wholesaler_id;
}
