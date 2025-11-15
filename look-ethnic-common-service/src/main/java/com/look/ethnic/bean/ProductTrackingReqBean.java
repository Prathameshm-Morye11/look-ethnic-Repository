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
public class ProductTrackingReqBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 6724667778145246922L;
	private String req_user_id;
	private String user_code;
	private String product_code;
	private String product_name;
	private BigDecimal net_amount;
	private String product_tracking_id;
	private String change_tracking_status;
}
