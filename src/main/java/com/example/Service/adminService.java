package com.example.Service;

import org.springframework.stereotype.Service;

import com.example.DTO.Response;
@Service
public interface adminService {

	public Response assignRoleInService(String email, String roleName);

}
