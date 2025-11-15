package com.look.ethnic.service;

import java.util.List;
import java.util.Map;

import com.look.ethnic.entity.Orders;

public interface OrdersService {

	public Orders createOrder(Orders order);

	public Orders updateOrder(String id, Map<String, Object> fieldsToUpdate, String req_user_id);

	public List<Orders> findOrder(String User_id);

	public Orders deleteOrder(String order_id);
}
