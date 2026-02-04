package com.ashish.practice.concepts.c20_one_to_many_join_table;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "c20_child")
public class Child20 {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String name;

	protected Child20() {
	}

	public Child20(String name) {
		this.name = name;
	}

	@Override
	public String toString() {
		return "Child20[id=" + id + ", name=" + name + "]";
	}
}
