package com.example.ServiceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.DTO.Response;
import com.example.DTO.appointmentdetailsDTO;
import com.example.DTO.userdetailsDTO;
import com.example.Entity.Appointment;
import com.example.Entity.User;
import com.example.Repository.appRepo;
import com.example.Repository.userRepository;
import com.example.Service.appService;
import com.example.Util.userNumberGenerator;

@Service
public class appServiceImpl implements appService {

	@Autowired
	private appRepo ar;

	@Autowired
	private userRepository ur;

	@Override
	public Response bookAppointmentInService(Appointment apt, String usernumber) {

		Response res = new Response();

		Appointment dbapp = ar.findByAppDrAndAppDateAndAppTimeAndHsptlName(apt.getAppDr(), apt.getAppDate(),
				apt.getAppTime(), apt.getHsptlName());

		User dbuser = ur.findByUserNumber(usernumber);

		// check appoint is empty
		if (apt != null) {

			// check usernumber is empty
			if (usernumber != null) {

				// check our db user with usernumber is null
				if (dbuser != null) {

					// check dr time slot is avialble or not.
					if (dbapp == null) {

						String number = userNumberGenerator.numberGenerator();
						apt.setAppNo(number);
						apt.setUser(dbuser);
						ar.save(apt);
						res.setMsg("Appointment Booked Successfully");
						return res;

					} else {
						res.setMsg("Doctor is not available..This slot is already booked");
						return res;

					}

				} else {
					res.setMsg("User not found with this usernumber");
					return res;

				}

			} else {
				res.setMsg("UserNo is Empty");
				return res;

			}

		} else {
			res.setMsg("Appintment is Empty");
			return res;

		}

	}

	@Override
	public userdetailsDTO getAppointmentInService(String usernumber) {

		userdetailsDTO udd = new userdetailsDTO();

		// here we need to used dto becoz inside appoin entity user is present if I get
		// appoin details in that case user details also get.
		// by using this method we can find user details with usernumber.
		User userdetails = ur.findByUserNumber(usernumber);
		if (userdetails != null) {

			udd.setFirstname(userdetails.getFirstname());
			udd.setLastname(userdetails.getLastname());
			udd.setMobileno(userdetails.getMobileno());
			udd.setAddress(userdetails.getAddress());

		}

		appointmentdetailsDTO apdto = new appointmentdetailsDTO();
		// by using this list i get listofapp with usernumber
		List<Appointment> listofapp = ar.findByUserUserNumber(usernumber);

		List<Appointment> apts = udd.getApt();
		for (Appointment appointment : listofapp) {

			apdto.setAppDr(appointment.getAppDr());
			apdto.setAppTime(appointment.getAppTime());
			apdto.setAppDate(appointment.getAppDate());
			apdto.setDrLocation(appointment.getDrLocation());
			apdto.setDrSpec(appointment.getDrSpec());
			apdto.setHsptlName(appointment.getHsptlName());
			apts.add(appointment);

		}
		udd.setApt(apts);
		return udd;
	}

}
