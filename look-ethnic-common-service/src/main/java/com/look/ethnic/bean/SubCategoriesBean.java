package com.look.ethnic.bean;

import java.io.Serializable;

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
public class SubCategoriesBean implements Serializable {
	/**
	* 
	*/
	private static final long serialVersionUID = 1272748441333149374L;
	private String req_user_id;
	private String category_id;
	private String category_code;
	private String category_name;
	private String category_image;
	private String subcategory_name;
	private String subcategory_image;
	private String sub_category_code;
	private String sub_category_id;
}
