package com.example.ServiceImpl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.DTO.Response;
import com.example.Entity.Login;
import com.example.Entity.User;
import com.example.Repository.loginRepo;
import com.example.Repository.userRepository;
import com.example.Service.userService;
import com.example.Util.userNumberGenerator;

@Service
public class userServiceImpl implements userService {

	Logger logger = LoggerFactory.getLogger(userServiceImpl.class);

	@Autowired
	private userRepository ur;

	@Autowired
	private loginRepo lr;

	@Override
	public Response registerUserInService(Login login) {

		// This is class Or used DTO here
		Response res = new Response();

		Login userDetails = lr.findByEmail(login.getEmail());

		// check login means both email and pass is null
		if (login != null) {

			// and user is null.
			if (login.getUser() != null) {

				// check email is null
				if (login.getEmail() != null) {

					// check pass is null
					if (login.getPassword() != null) {

						// check user is already register.
						if (userDetails == null) {
							String un = userNumberGenerator.numberGenerator();
							login.getUser().setUserNumber(un);
							lr.save(login);
							res.setMsg("Detail Register Successfully");
							return res;

						} else {

							res.setMsg("User Already Register");
							return res;
						}

					} else {
						res.setMsg("Password is Empty");
						return res;
					}

				} else {
					res.setMsg("Email is Empty");
					return res;
				}
			} else {
				res.setMsg("user is not found");
				return res;
			}
		} else {
			res.setMsg("Credentials is Empty");
			return res;
		}
	}
}