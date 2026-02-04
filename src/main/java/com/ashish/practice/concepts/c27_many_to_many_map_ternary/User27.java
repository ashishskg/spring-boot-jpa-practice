package com.ashish.practice.concepts.c27_many_to_many_map_ternary;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "c27_user")
public class User27 {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String username;

	protected User27() {
	}

	public User27(String username) {
		this.username = username;
	}

	@Override
	public String toString() {
		return "User27[id=" + id + ", username=" + username + "]";
	}
}
