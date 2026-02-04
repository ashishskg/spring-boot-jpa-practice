package com.ashish.practice.concepts.c15_one_to_one_shared_pk;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "c15_person_profile")
public class PersonProfile15 {
	@Id
	private Long id;

	@OneToOne
	@MapsId
	@JoinColumn(name = "person_id")
	private Person15 person;

	private String email;

	protected PersonProfile15() {
	}

	public PersonProfile15(Person15 person, String email) {
		this.person = person;
		this.email = email;
	}

	public Long getId() {
		return id;
	}

	public Person15 getPerson() {
		return person;
	}

	public String getEmail() {
		return email;
	}

	@Override
	public String toString() {
		return "PersonProfile15[id=" + id + ", email=" + email + "]";
	}
}
