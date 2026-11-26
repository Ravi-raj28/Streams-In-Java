package com.ravi.service;

import org.springframework.stereotype.Service;
import com.ravi.entity.UserInfo;

@Service
public class UserMgmtServiceImpl implements IUserMgmtService {
	
	
	@Override
	public String greetingsMsg() {

		return "Always stay happy";
	}


   @Override
	public String registerUser(UserInfo userInfo) {
		
		System.out.println("UserMgmtServiceImpl.registerUser()");
		
		System.out.println("UseInfo:: "+userInfo);
		
		if(userInfo==null)
		
			throw new IllegalArgumentException("User details must not be empty");
				
		else
						return "User registered successfully";
		
	}//method

	@Override
	public boolean deleteUser(Long mobileNumber) {
		
				
		System.out.println("UserMgmtServiceImpl.deleteUser()");
		System.out.println("Mobile Number::"+ mobileNumber);
		
		if(mobileNumber==null) {
			throw new IllegalArgumentException("Mobile number must not be empty");
		}//if
		
		
		else {
		return true;
		}
	}//method

	
}//class
