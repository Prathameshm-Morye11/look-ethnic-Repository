package com.look.ethnic.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Cart_Items {

	private String product_name;
	private String product_code;
	private int qauntity;
	private double price;
}
