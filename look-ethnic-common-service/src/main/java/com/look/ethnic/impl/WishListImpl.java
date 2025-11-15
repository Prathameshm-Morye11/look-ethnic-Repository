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

import com.look.ethnic.entity.Wishlist;
import com.look.ethnic.entity.Wishlist_items;
import com.look.ethnic.service.WishListService;
import com.look.ethnic.utils.DateUtils;
import com.mongodb.BasicDBObject;

@Service
public class WishListImpl implements WishListService {

	@Autowired
	private MongoTemplate mongoTemplate;

	@Override
	public Wishlist createWishlist(String userId) {
		// TODO Auto-generated method stub

		Wishlist wishList = new Wishlist();
		wishList.setUser_id(userId);
		wishList.setStatus("Active");
		wishList.setWishlist_items(new ArrayList<Wishlist_items>());
		LocalDateTime curDate = LocalDateTime.now();
		wishList.setCreation_date(curDate);
		wishList.setModification_date(curDate);
		wishList.setCreation_date_str(DateUtils.LocalDateTimeToString(curDate));
		wishList.setModification_date_str(DateUtils.LocalDateTimeToString(curDate));

		Wishlist createdWishList = mongoTemplate.save(wishList, "WISHLIST");

		return createdWishList;
	}

	@Override
	public Wishlist findWishListById(String userId) {
		// TODO Auto-generated method stub
		Query query = new Query(Criteria.where(Wishlist.Fields.user_id).is(userId));
		Wishlist wishList = mongoTemplate.findOne(query, Wishlist.class);
		return wishList;
	}

	@Override
	public Wishlist updateWishListList(String id, Map<String, Object> fieldsToUpdate, String req_user_id) {
		Query query = new Query(Criteria.where("_id").is(id));
		Update update = new Update();
		for (Map.Entry<String, Object> entry : fieldsToUpdate.entrySet()) {
			update.set(entry.getKey(), entry.getValue());
		}

		return mongoTemplate.findAndModify(query, update, FindAndModifyOptions.options().returnNew(true),
				Wishlist.class);
	}

	@Override
	public Wishlist removeWishListItem(String wishListId, String productCode) {
		// TODO Auto-generated method stub

		Query query = new Query(Criteria.where("_id").is(wishListId));

		BasicDBObject itemToRemove = new BasicDBObject("product_code", productCode);

		Update update = new Update().pull("wishlist_items", itemToRemove);

		Wishlist updatedWishList = mongoTemplate.findAndModify(query, update,
				FindAndModifyOptions.options().returnNew(true), Wishlist.class);
		return updatedWishList;
	}

}
