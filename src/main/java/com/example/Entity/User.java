package com.example.Entity;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;

import org.hibernate.annotations.Cascade;

import org.hibernate.annotations.Type;

import lombok.Data;

@Data
@Entity
public class User {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int uid;

	private String userNumber;

	private String firstname;

	private String lastname;

//	private String emailid;

//	private String password;

	private String gender;

	private String mobileno;

	private String address;

	private String zipcode;

	private String cnt;
	
    @OneToOne(cascade = CascadeType.DETACH)
    @JoinColumn
	private Roles role;

	@Type(type = "yes_no")
	private boolean status;
}
