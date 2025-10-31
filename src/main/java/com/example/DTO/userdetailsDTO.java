package com.example.DTO;

import java.util.ArrayList;
import java.util.List;

import com.example.Entity.Appointment;

import lombok.Data;

@Data
public class userdetailsDTO {
	
	private String firstname;
	
	private String lastname;

	private String mobileno;

	private String address;
	
	private List<Appointment> apt = new ArrayList<Appointment>();


}
