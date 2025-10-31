package com.example.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.DTO.Response;
import com.example.DTO.userdetailsDTO;
import com.example.Entity.Appointment;
import com.example.Repository.appRepo;
import com.example.Service.appService;

@RestController
@RequestMapping("/expo/api")
public class AppointmentController {

	@Autowired
	private appService as;

	@Autowired
	private appRepo ar;

	@PostMapping("/bookapt/{usernumber}")
	public ResponseEntity bookAppointment(@RequestBody Appointment apt, @PathVariable String usernumber) {

		Response response = as.bookAppointmentInService(apt, usernumber);

		return new ResponseEntity(response, HttpStatus.OK);
	}

	@GetMapping("/getappoidetails/{usernumber}")
	public ResponseEntity getAppDetails(@PathVariable String usernumber) {

		userdetailsDTO udd1 = as.getAppointmentInService(usernumber);

		return new ResponseEntity(udd1, HttpStatus.OK);
	}

}
