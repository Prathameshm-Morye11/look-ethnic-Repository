package com.look.ethnic.entity;

import java.util.List;

import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldNameConstants;

@Getter
@Setter
@AllArgsConstructor
@FieldNameConstants
@NoArgsConstructor
@Document(collection = "CATEGORIES")
public class Categories extends BaseEntity {

	private String category_name;
	private String category_code;
//	private List<Sub_Categories> sub_categories;
	private String category_image;
	private Boolean status;
}
