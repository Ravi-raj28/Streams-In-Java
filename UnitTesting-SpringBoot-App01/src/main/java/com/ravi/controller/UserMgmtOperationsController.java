package com.ravi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ravi.entity.UserInfo;
import com.ravi.service.IUserMgmtService;



@RestController
@RequestMapping("/user-api")
public class UserMgmtOperationsController {
	
	@Autowired
	private IUserMgmtService userService;
	
	private String resultMsg=null;
	
	@GetMapping("/msg")
	public ResponseEntity<String> showGreetingsMsg(){
		
		resultMsg=userService.greetingsMsg();
		
		return new ResponseEntity<String>(resultMsg,HttpStatus.OK);
		
	}//method
	
	
	@PostMapping("/save")
	public ResponseEntity<String> registerUserDetails(@RequestBody UserInfo userInfo){
		
		resultMsg=userService.registerUser(userInfo);
		
		return new ResponseEntity<String>(resultMsg,HttpStatus.CREATED);
		
	}

	@DeleteMapping("/delete/{mobileNumber}")
	public ResponseEntity<String> removeUserAccount(@PathVariable Long mobileNumber){
		
		boolean result=userService.deleteUser(mobileNumber);
		resultMsg=String.valueOf(result);
		
		return new ResponseEntity<String>(resultMsg,HttpStatus.OK);
	}
}
