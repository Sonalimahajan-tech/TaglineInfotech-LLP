package com.example.ServiceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.stereotype.Service;

import com.example.DTO.Response;
import com.example.Entity.Login;
import com.example.Entity.Roles;
import com.example.Entity.User;
import com.example.Repository.loginRepo;
import com.example.Repository.roleRepo;
import com.example.Repository.userRepository;
import com.example.Service.adminService;

@Service
public class adminServiceIMPL implements adminService {
	@Autowired
	private loginRepo lr;

	@Autowired
	private userRepository ur;

	@Autowired
	private roleRepo roleRepo;

	@Override
	public Response assignRoleInService(String email, String roleName) {
		Login dblogin = lr.findByEmail(email);
		Roles dbrole = roleRepo.findByRoleName(roleName);

		Response res = new Response();
		// check email is empty.
		if (email != null) {

			// check roleName is empty
			if (roleName != null) {

				if (dblogin.getEmail().equals(email)) {

					User user = dblogin.getUser();
					user.setRole(dbrole);
					ur.save(user);

					res.setMsg("Roles Assigned Successfully");

				} else {
					res.setMsg("Email is Invalid...Contact to administrator");

				}

			} else {

				res.setMsg("Role is empty");

			}

		} else {

			res.setMsg("Email Is Empty");

		}
		return res;

	}

}
