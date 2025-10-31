package com.example.ServiceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.DTO.Response;
import com.example.Entity.Roles;
import com.example.Repository.roleRepo;
import com.example.Service.rolesService;

@Service
public class rolseServiceIMPL implements rolesService {
	@Autowired
	private roleRepo rr;

	@Override
	public Response addRoleInService(Roles role) {

		Response res = new Response();

		Roles roleInDb = rr.findByRoleName(role.getRoleName());

		// check role is empty.
		if (role.getRoleName() != null) {

			//check role is assigned or not.
			if (roleInDb == null) {

				rr.save(role);
				res.setMsg("Role Added Successfully");
				return res;
			} else {
				res.setMsg("Roles Already Assigned");
				return res;
			}

		} else {
			res.setMsg("role is Empty");
			return res;
		}

	}

}
