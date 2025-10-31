package com.example.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.DTO.LoginDetailDTO;
import com.example.DTO.Response;
import com.example.Entity.Login;
import com.example.Service.loginService;

@RestController
@RequestMapping("/expo/api")
public class loginCotroller {

	@Autowired
	private loginService ls;

	@GetMapping("/loginUser")
	public ResponseEntity loginUser(@RequestBody Login login) {

		LoginDetailDTO ldd = ls.loginUserInService(login);

		return new ResponseEntity(ldd, HttpStatus.OK);

	}
	
	@PutMapping("/forgetPassword")
	public ResponseEntity forgetPassword(@RequestBody Login login){
		Response response = ls.forgetPasswordInService(login);
		return new ResponseEntity(response, HttpStatus.OK);
		
	}

}
