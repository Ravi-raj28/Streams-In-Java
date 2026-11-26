package com.ravi.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserInfo {
	
	private String fullName;
	private String profession;
	private Long mobileNumber;
	private String gender;

}
