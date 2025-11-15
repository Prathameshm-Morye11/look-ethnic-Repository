package com.look.ethnic.bean;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import com.look.ethnic.enums.TRACKING_STATUS;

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
public class ProductTrackingResBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -3658886984079944879L;
	private String user_id;
	private List<TRACKING_STATUS> tracking_status = new ArrayList<>();
	private String status;
	private BigDecimal net_amount;
	private String product_code;
	private String product_name;
	private String message;
}
