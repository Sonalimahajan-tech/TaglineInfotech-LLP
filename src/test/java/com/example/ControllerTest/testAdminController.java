package com.example.ControllerTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.Controller.AdminController;
import com.example.DTO.Response;
import com.example.Service.adminService;

@WebMvcTest(controllers = AdminController.class)
public class testAdminController {
	
	 @Autowired
	   private AdminController adminController;
	 @Autowired
	 private adminService ser;
	@Autowired
	private MockMvc mockmvc;

	@Test
	public void testassignRole() throws Exception {

//		String email="",  roleName="";
//		Response response = as.assignRoleInService(email, roleName);
//
//		return new ResponseEntity(response, HttpStatus.OK);
		
		// for this line our getmapping api will call.
		MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.get("/expo/api/assignRole/abc@gmail.com/Admin");

		// for mockmvc.perform apla call "/exponent" la jail and ti api heat hoil ani
		// andReturn mule aplyala Hii Exponent Milel.
		MvcResult result = mockmvc.perform(requestBuilder).andReturn();

		// calling nantr hya line mule aplaya response milto and result.getResponse
		// hyachane apn response la baher kadhl.
		MockHttpServletResponse response = result.getResponse();

		int status = response.getStatus();

		String string = response.getContentAsString();

		assertEquals(status, 200);
		System.out.println(string);
	}

}
