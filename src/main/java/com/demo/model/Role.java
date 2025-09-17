package com.demo.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Role {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	private String roleName; 

	@OneToMany(mappedBy = "roles", cascade = CascadeType.ALL)
	private List<User> users;

	public int getRid() {
		return id;
	}

	public void setRid(int id) {
		this.id = id;
	}

	public String getRoleName() {
		return roleName;
	}

	public void setRoleName(String roleName) {
		this.roleName = roleName;
	}

	public List<User> getUsers() {
		return users;
	}

	public void setUsers(List<User> users) {
		this.users = users;
	}

	
}
