package com.example.Controller;

import javax.xml.ws.http.HTTPBinding;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.DTO.Response;
import com.example.Entity.Login;
import com.example.Entity.User;
import com.example.Service.loginService;
import com.example.Service.userService;
import com.example.ServiceImpl.userServiceImpl;

@RestController
@RequestMapping("/expo/api")
public class UserController {
	Logger logger = LoggerFactory.getLogger(UserController.class);

	@Autowired
	private userService us;
	

	@PostMapping("/registeruser")
	public ResponseEntity<?> registerUser(@RequestBody Login login) {

		Response response = us.registerUserInService(login);

		return new ResponseEntity(response, HttpStatus.OK);

	}
	
	

}
