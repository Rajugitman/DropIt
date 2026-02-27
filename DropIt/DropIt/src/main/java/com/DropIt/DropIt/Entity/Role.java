package com.DropIt.DropIt.Entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Data;

@Entity
@Data
public class Role {
	@Id
	private int roleId;
	private String roleName;
	
	@OneToMany(mappedBy = "role")
	private List<User> listOfUserInRole;
}
