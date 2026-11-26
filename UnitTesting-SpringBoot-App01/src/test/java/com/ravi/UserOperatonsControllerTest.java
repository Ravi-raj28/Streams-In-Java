package com.ravi;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ravi.advice.GlobalExceptionHandler;
import com.ravi.controller.UserMgmtOperationsController;
import com.ravi.entity.UserInfo;
import com.ravi.service.IUserMgmtService;

@WebMvcTest(value=UserMgmtOperationsController.class)
@Import(UserOperatonsControllerTest.TestConfig.class)
public class UserOperatonsControllerTest {

	
	@Autowired
    private IUserMgmtService userService;
	
	@Autowired
	private  MockMvc mockMvc;
	
	 @TestConfiguration
	static class TestConfig {
	
	    @Bean
	    public IUserMgmtService userService() {
	        return Mockito.mock(IUserMgmtService.class);
	    }//method
	    
	    @Bean
	    public GlobalExceptionHandler globalExceptionHandler() {
	    return new GlobalExceptionHandler();
	   }//method
	 }//class
	
	@Test
	public void testGreetingsMessage() throws Exception{
		
		//prepare dummy functionality for mock service class objects method
     Mockito.when(userService.greetingsMsg())
                              .thenReturn("Stay always happy");
     
     //Send HTTP request
     mockMvc.perform(get("/user-api/msg"))
                                    .andExpect(status().isOk())
                                    .andExpect(content().string("Stay always happy"));
		
	}//method
	
	@Test
	public void testSaveUserDetails() throws Exception{
		
		UserInfo userInfo=new UserInfo();
		
		userInfo.setFullName("Raviraj Ibitwar");
		userInfo.setGender("Male");
		userInfo.setMobileNumber(1234567890L);
		userInfo.setProfession("Software Engineer");
		
		//Prepare dummy functionality for mock service class object method
		Mockito.when(userService.registerUser(userInfo)).thenReturn("User registered successfully");
		
		//Convert object data to JSON
		ObjectMapper mapper=new ObjectMapper();
		
		String jsonConent=mapper.writeValueAsString(userInfo);
		
			
		//Send HTTP request
		mockMvc.perform(post("/user-api/save")
				 .contentType(MediaType.APPLICATION_JSON)
				 .content(jsonConent))
				 .andExpect(status().isCreated())
				 .andExpect(content().string("User registered successfully"));
		                                        	
	}
	
	@Test
	public void testWithEmptyValues() throws Exception{
		
		UserInfo userInfo = new UserInfo();
	   		
		Mockito.when(userService.registerUser(Mockito.any()))
        .thenThrow(new IllegalArgumentException("User details must not be empty"));
		 
		 ObjectMapper mapper = new ObjectMapper();
	    String json = mapper.writeValueAsString(userInfo);
					
				//Send HTTP request
				mockMvc.perform(post("/user-api/save")
						 .contentType(MediaType.APPLICATION_JSON)
						 .content(json)) // valid but empty JSON
						 .andExpect(status().isBadRequest()) ;
		
	}//method
 	
	@Test
	 public void testDeleteUser() throws Exception{
		
		//Define functionality for service class method
		Mockito.when(userService.deleteUser(98765432L)).thenReturn(true);
		
		//Send HTTP request
		mockMvc.perform(delete("/user-api/delete/98765432"))
		                               .andExpect(status().isOk());
		
	 }//method
	
	@Test
	public void testDeleteUserWhenEmptyInput() throws Exception{
		
		//Define functionality for service class method
				Mockito.when(userService.deleteUser(98765433L)).
				                        thenThrow(new IllegalArgumentException("Mobile number must not be empty"));
				
				//Send HTTP request
				mockMvc.perform(delete("/user-api/delete/98765433"))
				                               .andExpect(status().isBadRequest());
		
	}//method
	
}// class
