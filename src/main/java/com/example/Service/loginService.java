package com.example.Service;

import com.example.DTO.LoginDetailDTO;
import com.example.DTO.Response;
import com.example.Entity.Login;

public interface loginService {

	public LoginDetailDTO loginUserInService(Login login);

	public Response forgetPasswordInService(Login login);

}
