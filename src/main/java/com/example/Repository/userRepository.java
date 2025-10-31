package com.example.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Entity.Roles;
import com.example.Entity.User;

@Repository
public interface userRepository extends JpaRepository<User, Integer> {
	
	public User findByUserNumber(String usernumber);

}
