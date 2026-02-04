package com.ashish.practice.concepts.c25_many_to_many_ternary;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "c25_user")
public class User25 {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String username;

	protected User25() {
	}

	public User25(String username) {
		this.username = username;
	}

	@Override
	public String toString() {
		return "User25[id=" + id + ", username=" + username + "]";
	}
}
