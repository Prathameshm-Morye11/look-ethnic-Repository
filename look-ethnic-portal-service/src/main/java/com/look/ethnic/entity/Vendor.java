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
@Document(collection = "VENDOR")
@FieldNameConstants
public class Vendor extends BaseEntity {

	private String code;
	private String name;
	private String address;
	private String city;
	private String state;
	private String pin_code;
	private String country;
	private StatusType status;
	private BigDecimal pricing;

}
