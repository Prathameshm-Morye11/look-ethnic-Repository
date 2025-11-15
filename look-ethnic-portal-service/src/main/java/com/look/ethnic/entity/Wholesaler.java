package com.look.ethnic.entity;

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
@Document(collection = "WHOLESALER")
@FieldNameConstants
public class Wholesaler extends BaseEntity {

	private String code;
	private String address;
	private String city;
	private String state;
	private String pin_code;
	private String country;
	private String name;
	private StatusType status;
}
