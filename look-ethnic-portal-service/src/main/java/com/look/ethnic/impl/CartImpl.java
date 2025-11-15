package com.look.ethnic.impl;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

import com.look.ethnic.entity.Cart;
import com.look.ethnic.entity.Cart_Items;
import com.look.ethnic.service.CartService;
import com.look.ethnic.utils.DateUtils;
import com.mongodb.BasicDBObject;

@Service
public class CartImpl implements CartService {

	@Autowired
	private MongoTemplate mongoTemplate;

	@Override
	public Cart createCart(String userId) {
		// TODO Auto-generated method stub
		Cart cart = new Cart();
		cart.setUser_id(userId);
		cart.setStatus("Active");
		cart.setCart_items(new ArrayList<Cart_Items>());
		LocalDateTime curDate = LocalDateTime.now();
		cart.setCreation_date(curDate);
		cart.setModification_date(curDate);
		cart.setCreation_date_str(DateUtils.LocalDateTimeToString(curDate));
		cart.setModification_date_str(DateUtils.LocalDateTimeToString(curDate));

		Cart createdCart = mongoTemplate.save(cart, "CART");

		return createdCart;
	}

	@Override
	public Cart findCartListById(String userId) {
		// TODO Auto-generated method stub
		Query query = new Query(Criteria.where(Cart.Fields.user_id).is(userId));
		Cart cartList = mongoTemplate.findOne(query, Cart.class);
		return cartList;
	}

	@Override
	public Cart updateCartList(String id, Map<String, Object> fieldsToUpdate, String req_user_id) {
		Query query = new Query(Criteria.where("_id").is(id));
		Update update = new Update();

		for (Map.Entry<String, Object> entry : fieldsToUpdate.entrySet()) {
			update.set(entry.getKey(), entry.getValue());
		}

		return mongoTemplate.findAndModify(query, update, FindAndModifyOptions.options().returnNew(true), Cart.class);
	}

	@Override
	public Cart removeCartListItem(String cartListId, String productCode) {
		// TODO Auto-generated method stub
		Query query = new Query(Criteria.where("_id").is(cartListId));

		BasicDBObject itemToRemove = new BasicDBObject("product_code", productCode);

		Update update = new Update().pull("cart_items", itemToRemove);

		Cart updatedWishList = mongoTemplate.findAndModify(query, update,
				FindAndModifyOptions.options().returnNew(true), Cart.class);
		return updatedWishList;
	}

}
