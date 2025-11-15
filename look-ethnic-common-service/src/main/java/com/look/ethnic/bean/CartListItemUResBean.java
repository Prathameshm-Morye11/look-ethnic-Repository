package com.look.ethnic.bean;

import java.util.List;

import com.look.ethnic.entity.Cart_Items;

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
public class CartListItemUResBean {
	private List<Cart_Items> cart_items;
}
