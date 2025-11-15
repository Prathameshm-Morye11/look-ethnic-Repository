package com.look.ethnic.entity;

import java.math.BigDecimal;

import org.springframework.data.mongodb.core.mapping.Document;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.FieldNameConstants;

@Getter
@Setter
@ToString(callSuper = true)
@AllArgsConstructor
@NoArgsConstructor
@FieldNameConstants
@Document(collection = "PRODUCTS")
@JsonIgnoreProperties(ignoreUnknown = true)
public class Products extends BaseEntity {

	private String product_code;
	private String product_name;
	private String sub_category_code;
	private String category_code;
	private String sub_category_id;
	private String category_id;
	private String product_image;
	private BigDecimal gross_amount;
	private BigDecimal discount;
	private BigDecimal net_amount;
	private BigDecimal tax;
	private int quantity;
	private Boolean new_product;
	private Boolean status;
}
