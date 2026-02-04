package com.ashish.practice.concepts.c18_one_to_one_join_table;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "c18_locker")
public class Locker18 {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String code;

	protected Locker18() {
	}

	public Locker18(String code) {
		this.code = code;
	}

	public Long getId() {
		return id;
	}

	@Override
	public String toString() {
		return "Locker18[id=" + id + ", code=" + code + "]";
	}
}
