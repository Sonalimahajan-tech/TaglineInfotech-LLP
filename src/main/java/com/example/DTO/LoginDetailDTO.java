package com.example.DTO;

import javax.persistence.Transient;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;

@Data
public class LoginDetailDTO {
	
	private String firstname;
	
	private String lastname;
	
	private String cnt;
	
//	@JsonInclude(JsonInclude.Include.NON_NULL)
	private String msg;

}
