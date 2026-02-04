package com.ashish.practice.concepts.c21_one_to_many_embeddable;

import java.util.LinkedHashSet;
import java.util.Set;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "c21_person")
public class Person21 {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String name;

	@ElementCollection
	@CollectionTable(name = "c21_person_phones", joinColumns = @JoinColumn(name = "person_id"))
	private Set<Phone21> phones = new LinkedHashSet<>();

	protected Person21() {
	}

	public Person21(String name) {
		this.name = name;
	}

	public Set<Phone21> getPhones() {
		return phones;
	}

	@Override
	public String toString() {
		return "Person21[id=" + id + ", name=" + name + ", phones=" + phones + "]";
	}
}
