package com.look.ethnic.entity;

import java.math.BigDecimal;

import org.springframework.data.mongodb.core.mapping.Document;

import com.look.ethnic.enums.StatusType;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldNameConstants;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "WHOLE_SALER_BARGAINING")
@FieldNameConstants
public class Whole_Saler_Bargaining {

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
	private StatusType status;
}
