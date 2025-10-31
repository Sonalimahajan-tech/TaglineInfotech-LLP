package com.example.ServiceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.DTO.LoginDetailDTO;
import com.example.DTO.Response;
import com.example.Entity.Login;
import com.example.Repository.loginRepo;
import com.example.Service.loginService;

@Service
public class loginServiceIMpl implements loginService {

	@Autowired
	private loginRepo lr;

	@Override
	public LoginDetailDTO loginUserInService(Login login) {

		LoginDetailDTO ldd = new LoginDetailDTO();

		Login loginDetailsInDb = lr.findByEmailAndPassword(login.getEmail(), login.getPassword());
		System.out.println(loginDetailsInDb);
		// check email is empty.
		if (login.getEmail() != null) {

			// check pass is empty.
			if (login.getPassword() != null) {

				// if user put wrong email and pass and this email pass not present in db then
				// user get msg cred invalid.
				if (loginDetailsInDb != null) {

					// if status is active and email pass correct then login success.
					if (loginDetailsInDb.getUser().isStatus()) {

						ldd.setFirstname(loginDetailsInDb.getUser().getFirstname());
						ldd.setLastname(loginDetailsInDb.getUser().getLastname());
						ldd.setCnt(loginDetailsInDb.getUser().getCnt());
						// ldd.setMsg("Credential Valid");
						return ldd;

					} else {

						ldd.setMsg("Your status is inactive contact to administrator");
						return ldd;
					}

				} else {
					ldd.setMsg("Credential Invalid");
					return ldd;
				}

			} else {
				ldd.setMsg("Password is Empty");
				return ldd;
			}

		} else {
			ldd.setMsg("Email is Empty");
			return ldd;
		}

	}

	@Override
	public Response forgetPasswordInService(Login login) {
		// check email is empty if user not put
		// check email is already present or not in db.

		Response res = new Response();

		Login emailindb = lr.findByEmail(login.getEmail());

		if (login.getEmail() != null) {

			if (emailindb != null) {

				emailindb.setPassword(login.getPassword());
				lr.save(emailindb);
				res.setMsg("Password Updated Success");

			} else {
				res.setMsg("Email does not present in db");

			}

		} else {
			res.setMsg("Email Is Empty");
		}
		return res;
	}
}