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
public class WishListUReqBean {

	private String req_user_id;
	private String wishList_id;
	private String user_id;
	private String product_name;
	private String product_code;
	private int qauntity;
	private double price;
}
