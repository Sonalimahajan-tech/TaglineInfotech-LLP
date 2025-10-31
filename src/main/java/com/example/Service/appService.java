package com.example.Service;

import com.example.DTO.Response;
import com.example.DTO.userdetailsDTO;
import com.example.Entity.Appointment;

public interface appService {

	public Response bookAppointmentInService(Appointment apt, String usernumber);

	public userdetailsDTO getAppointmentInService(String usernumber);

}
