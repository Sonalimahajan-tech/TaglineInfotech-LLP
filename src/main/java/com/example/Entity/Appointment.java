package com.example.Entity;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;

import org.hibernate.annotations.ManyToAny;

import lombok.Data;

@Entity
@Data
public class Appointment {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	private String appNo;

	private String age;

	private String mbNo;

	private String gender;

	private String appDr;

	private String drLocation;

	private String hsptlName;

	private String appDate;

	private String appTime;

	private String drSpec;

	@ManyToOne(cascade = CascadeType.ALL)
	private User user;

}
