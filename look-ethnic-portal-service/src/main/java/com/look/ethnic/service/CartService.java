package com.look.ethnic.service;

import java.util.Map;

import com.look.ethnic.entity.Cart;


public interface CartService {

	public Cart createCart(String userId);

	public Cart findCartListById(String userId);

	public Cart updateCartList(String id, Map<String, Object> fieldsToUpdate, String req_user_id);

	public Cart removeCartListItem(String cartListId, String productCode);

}
