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
public class ProductResBean implements Serializable {
	/**
	* 
	*/
	private static final long serialVersionUID = 5883706611157864562L;
	private String message;
}
