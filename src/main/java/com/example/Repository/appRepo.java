package com.example.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Entity.Appointment;
import com.example.Entity.User;



@Repository
public interface appRepo extends JpaRepository<Appointment, Integer> {

	public Appointment findByAppDrAndAppDateAndAppTimeAndHsptlName(String appDr, String appDate,String appTime, String hsptlName);
	
	public List<Appointment> findByUserUserNumber(String usernumber);


}

