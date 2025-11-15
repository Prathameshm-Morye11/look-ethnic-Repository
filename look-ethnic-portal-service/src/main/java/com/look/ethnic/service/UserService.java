package com.look.ethnic.service;

import java.util.List;
import java.util.Map;

import com.look.ethnic.bean.UserFindAllBean;
import com.look.ethnic.entity.Users;


public interface UserService {

	public Users createUser(Users user);

	public List<Users> findAllUsersByFilter(UserFindAllBean requestData);

	public Users findById(String id);

	public Users updateUser(String id, Map<String, Object> fieldsToUpdate, String req_user_id);

	public Users findByCode(String code);
	
	public Users findByFields(String username);
	
	public Users findOne(UserFindAllBean requestData);
}
