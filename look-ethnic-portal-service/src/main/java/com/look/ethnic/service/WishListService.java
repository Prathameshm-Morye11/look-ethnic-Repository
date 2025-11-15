package com.look.ethnic.service;

import java.util.Map;

import com.look.ethnic.entity.Wishlist;

public interface WishListService {

	public Wishlist createWishlist(String userId);

	public Wishlist findWishListById(String userId);

	public Wishlist updateWishListList(String id, Map<String, Object> fieldsToUpdate, String req_user_id);

	public Wishlist removeWishListItem(String wishListId, String productCode);
}
