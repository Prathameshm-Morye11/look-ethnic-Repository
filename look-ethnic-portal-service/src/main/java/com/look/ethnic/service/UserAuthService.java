package com.look.ethnic.service;

import java.util.Map;

import com.look.ethnic.entity.User_Auth;

public interface UserAuthService {

	public User_Auth createAuth(User_Auth user_auth);

	public User_Auth findAuthByUserCode(String user_code);
	
	public User_Auth updateUserAuth(String userAuthId, Map<String, Object> fieldsToUpdate, String req_user_id);
}
