package com.look.ethnic.bean;

import java.io.Serializable;
import java.math.BigDecimal;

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
public class ProductReqBean implements Serializable {
	/**
	* 
	*/
	private static final long serialVersionUID = -4737704622254200954L;
	private String req_user_id;
	private String product_name;
	private String product_id;
	private String product_code;
	private String category_id;
	private String sub_category_id;
	private String product_image;
	private BigDecimal gross_amount;
	private BigDecimal discount;
	private BigDecimal net_amount;
	private BigDecimal tax;
	private int quantity;
	private boolean new_product;
	private String address;
	private String city;
	private String state;
	private String pin_code;
	private String country;
	private String currency_code;
	private String country_code;
}
