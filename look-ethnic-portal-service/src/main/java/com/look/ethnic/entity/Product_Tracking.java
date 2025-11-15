package com.look.ethnic.entity;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.springframework.data.mongodb.core.mapping.Document;

import com.look.ethnic.enums.TRACKING_STATUS;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldNameConstants;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldNameConstants
@Document(collection = "PRODUCT_TRACKING")
public class Product_Tracking extends BaseEntity {

	private String user_id;
	private String user_code;
	private List<TRACKING_STATUS> tracking_status = new ArrayList<>();
	private String status;
	private BigDecimal net_amount;
	private String product_code;
	private String product_name;
}
