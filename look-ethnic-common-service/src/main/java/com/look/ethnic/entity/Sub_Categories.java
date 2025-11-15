package com.look.ethnic.entity;

import org.springframework.data.mongodb.core.mapping.Document;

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
@Document(collection = "SUB_CATEGORIES")
public class Sub_Categories extends BaseEntity {

	private String sub_category_name;
	private String sub_category_code;
	private String sub_category_image;
	private String category_id;
	private String category_code;
	private Boolean status;
}
