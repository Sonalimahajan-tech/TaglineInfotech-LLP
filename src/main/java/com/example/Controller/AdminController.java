 package com.example.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.DTO.Response;
import com.example.Service.adminService;

@RestController
@RequestMapping("/expo/api")
public class AdminController {
	
	
	private adminService as ;
	
	
	@PostMapping("/assignRole/{email}/{roleName}")
	public ResponseEntity assignRole(@PathVariable String email, @PathVariable String roleName) {
		
	Response response =	as.assignRoleInService(email, roleName);
		
		return new ResponseEntity(response,HttpStatus.OK);
	}

}
