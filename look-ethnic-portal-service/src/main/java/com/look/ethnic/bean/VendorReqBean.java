package com.look.ethnic.bean;

import java.math.BigDecimal;

import com.look.ethnic.enums.StatusType;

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
public class VendorReqBean {

	private String req_user_id;
	private String vendor_id;
	private String vendor_code;
	private String name;
	private String address;
	private String city;
	private String state;
	private String pin_code;
	private String country;
	private StatusType status;
	private BigDecimal pricing;
	private String from_date;
	private String to_date;
}
