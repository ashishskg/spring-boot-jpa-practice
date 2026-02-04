package com.ashish.practice.concepts.c25_many_to_many_ternary;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "c25_item")
public class Item25 {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String name;

	protected Item25() {
	}

	public Item25(String name) {
		this.name = name;
	}

	@Override
	public String toString() {
		return "Item25[id=" + id + ", name=" + name + "]";
	}
}
