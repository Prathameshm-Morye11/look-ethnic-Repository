package com.look.ethnic.entity;

import lombok.Getter;

public class Constants {

	public enum DELIVERY_STATUS {

		ORDER_CONFIRMED("Order Confirmed"), SHIPPED("Shipped"), OUT_FOR_DELIVERY("Out For Delivery"),
		DELIVERED("Delivered");

		@Getter
		private String value;

		private DELIVERY_STATUS(String value) {
			this.value = value;
		}
	}
}
