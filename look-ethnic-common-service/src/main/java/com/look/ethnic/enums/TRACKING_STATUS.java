package com.look.ethnic.enums;

import lombok.Getter;

public enum TRACKING_STATUS {

	ORDER_CONFIRMED("Order Confirmed"), SHIPPED("Shipped"), OUT_FOR_DELIVERY("Out For Delivery"),
	DELIVERED("Delivered");

	@Getter
	private String value;

	private TRACKING_STATUS(String value) {
		this.value = value;
	}
}
