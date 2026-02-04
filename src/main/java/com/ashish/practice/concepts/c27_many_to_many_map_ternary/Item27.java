package com.ashish.practice.concepts.c27_many_to_many_map_ternary;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "c27_item")
public class Item27 {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String name;

	protected Item27() {
	}

	public Item27(String name) {
		this.name = name;
	}

	@Override
	public String toString() {
		return "Item27[id=" + id + ", name=" + name + "]";
	}
}
