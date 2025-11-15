package com.look.ethnic.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.look.ethnic.bean.CardListUReqBean;
import com.look.ethnic.bean.CartListItemUResBean;
import com.look.ethnic.bean.FindCartReqBean;
import com.look.ethnic.bean.WishListUReqBean;
import com.look.ethnic.entity.Cart;
import com.look.ethnic.entity.Cart_Items;
import com.look.ethnic.entity.Users;
import com.look.ethnic.service.CartService;
import com.look.ethnic.service.UserService;

@RestController
@RequestMapping("/cartController")
public class CartController {

	@Autowired
	private UserService userService;

	@Autowired
	private CartService cartService;

	@PostMapping("/findCartDetailsByUserId")
	public Cart findCartByUserId(@RequestBody FindCartReqBean requestData) throws IllegalAccessException {

		Users req_user = validateUser(requestData.getReq_user_id());
		Users user = validateUser(requestData.getUser_id());

		Cart cart = cartService.findCartListById(user.getId());

		return cart;

	}

	@PostMapping("/updateCartList")
	public CartListItemUResBean updateWishList(@RequestBody WishListUReqBean requestData)
			throws IllegalAccessException {

		Users req_user = validateUser(requestData.getReq_user_id());
		Users user = validateUser(requestData.getUser_id());

		Cart cartList = cartService.findCartListById(user.getId());
		CartListItemUResBean cartItemResBean = new CartListItemUResBean();
		if (cartList != null) {
			Cart_Items cartItems = new Cart_Items();
			cartItems.setPrice(requestData.getPrice());
			cartItems.setProduct_code(requestData.getProduct_code());
			cartItems.setProduct_name(requestData.getProduct_name());
			cartItems.setQauntity(requestData.getQauntity());
			List<Cart_Items> lstItems = cartList.getCart_items();
			lstItems.add(cartItems);
			Map<String, Object> fieldsToUpdate = new HashMap<>();
			fieldsToUpdate.put(Cart.Fields.cart_items, lstItems);

			cartList = cartService.updateCartList(cartList.getId(), fieldsToUpdate, requestData.getReq_user_id());

			cartItemResBean.setCart_items(cartList.getCart_items());
		}

		return cartItemResBean;
	}

	@PostMapping("/removeCartListItem")
	public CartListItemUResBean removeCartListItem(@RequestBody CardListUReqBean requestData)
			throws IllegalAccessException {

		Users req_user = validateUser(requestData.getReq_user_id());
		Users user = validateUser(requestData.getUser_id());

		Cart updatedCartItemList = null;
		if (user != null) {
			updatedCartItemList = cartService.removeCartListItem(requestData.getCartList_id(),
					requestData.getProduct_code());
		} else {
			throw new IllegalAccessException("Invalid User Id");
		}

		CartListItemUResBean cartListItemUResBean = new CartListItemUResBean();

		cartListItemUResBean.setCart_items(updatedCartItemList.getCart_items());
		return cartListItemUResBean;

	}

	public Users validateUser(String userId) throws IllegalAccessException {

		Users user = userService.findById(userId);
		if (user == null) {
			throw new IllegalAccessException("Invalid in_user_id");
		}

		return user;
	}
}
