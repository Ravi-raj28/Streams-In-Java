package com.ravi.service;

import com.ravi.entity.UserInfo;

public interface IUserMgmtService {

	public String greetingsMsg();
	public String registerUser(UserInfo userIfno);
	public boolean deleteUser(Long mobilenumber);
}
