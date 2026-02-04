package com.ashish.practice.concepts.c17_one_to_one_join_column;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "c17_user")
public class User17 {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String username;

	protected User17() {
	}

	public User17(String username) {
		this.username = username;
	}

	public Long getId() {
		return id;
	}

	@Override
	public String toString() {
		return "User17[id=" + id + ", username=" + username + "]";
	}
}
