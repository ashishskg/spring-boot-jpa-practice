package com.ashish.practice.concepts.c16_one_to_one_pk_join_column;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "c16_passport")
public class PersonPassport16 {
	@Id
	private Long id;

	@OneToOne
	@MapsId
	@JoinColumn(name = "person_id")
	private Person16 person;

	private String passportNo;

	protected PersonPassport16() {
	}

	public PersonPassport16(Person16 person, String passportNo) {
		this.person = person;
		this.passportNo = passportNo;
	}

	@Override
	public String toString() {
		return "PersonPassport16[id=" + id + ", passportNo=" + passportNo + "]";
	}
}
