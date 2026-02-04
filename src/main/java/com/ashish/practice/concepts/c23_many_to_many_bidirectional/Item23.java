package com.ashish.practice.concepts.c23_many_to_many_bidirectional;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "c23_item")
public class Item23 {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String name;

	@ManyToMany(mappedBy = "items")
	private Set<Category23> categories = new HashSet<>();

	protected Item23() {
	}

	public Item23(String name) {
		this.name = name;
	}

	@Override
	public String toString() {
		return "Item23[id=" + id + ", name=" + name + "]";
	}
}
