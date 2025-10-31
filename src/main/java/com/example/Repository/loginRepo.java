package com.example.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Entity.Login;

@Repository
public interface loginRepo extends JpaRepository<Login, Integer> {

	public Login findByEmail(String emailid);
	
	public Login findByEmailAndPassword(String email,String Pass);

}
