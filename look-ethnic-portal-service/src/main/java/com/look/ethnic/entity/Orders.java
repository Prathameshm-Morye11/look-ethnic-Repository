package com.look.ethnic.entity;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.springframework.data.mongodb.core.mapping.Document;

import com.look.ethnic.entity.Constants.DELIVERY_STATUS;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldNameConstants;

@Getter
@Setter
@AllArgsConstructor
@Document(collection = "ORDERS")
@FieldNameConstants
@NoArgsConstructor
public class Orders extends BaseEntity{

	private String order_code;
	private String product_code;
	private String product_name;
	private String address;
	private String city;
	private String state;
	private String pin_code;
	private String country;
	private BigDecimal gross_amount;
	private BigDecimal discount;
	private BigDecimal net_amount;
	private BigDecimal tax;
	private String country_code;
	private String currency_code;
	private String quantity;
	private String status;
	private String user_id;
	private List<DELIVERY_STATUS> delivery_status = new ArrayList<>();

}
