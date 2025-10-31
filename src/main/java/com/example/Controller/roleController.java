package com.example.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.DTO.Response;
import com.example.Entity.Roles;
import com.example.Service.rolesService;

@RestController
@RequestMapping("/expo/api")
public class roleController {
	
	@Autowired
	private rolesService rs;
	
	@PostMapping("/addRole")
	public ResponseEntity addRoles(@RequestBody Roles role) {
		
		Response response = rs.addRoleInService(role);
		
		return new ResponseEntity(response,HttpStatus.OK);
		
	}

}
