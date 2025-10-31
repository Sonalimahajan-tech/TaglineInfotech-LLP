package com.example.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.Entity.Roles;
 
@Repository
public interface roleRepo extends JpaRepository<Roles, Integer> {
	
	public Roles findByRoleName(String rolename);

}
