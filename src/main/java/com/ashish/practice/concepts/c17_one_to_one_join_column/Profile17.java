package com.ashish.practice.concepts.c17_one_to_one_join_column;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "c17_profile")
public class Profile17 {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@OneToOne
	@JoinColumn(name = "user_id", unique = true)
	private User17 user;

	private String about;

	protected Profile17() {
	}

	public Profile17(User17 user, String about) {
		this.user = user;
		this.about = about;
	}

	@Override
	public String toString() {
		return "Profile17[id=" + id + ", about=" + about + "]";
	}
}
