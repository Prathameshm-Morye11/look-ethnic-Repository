package com.look.ethnic.bean;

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
public class WholeSalerReqBean {

	private String req_user_id;
	private String product_name;
	private String product_id;
	private String product_code;
	private String category_id;
	private String category_code;
	private String sub_category_id;
	private String sub_category_code;
	private String product_image;
	private BigDecimal gross_amount = BigDecimal.ZERO;
	private BigDecimal discount = BigDecimal.ZERO;
	private BigDecimal net_amount = BigDecimal.ZERO;
	private int quantity;
	private String whole_saler_name;
}
