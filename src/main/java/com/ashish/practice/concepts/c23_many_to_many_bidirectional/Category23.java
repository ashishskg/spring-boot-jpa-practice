package com.ashish.practice.concepts.c23_many_to_many_bidirectional;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "c23_category")
public class Category23 {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String name;

	@ManyToMany(cascade = CascadeType.PERSIST)
	@JoinTable(
			name = "c23_category_item",
			joinColumns = @JoinColumn(name = "category_id"),
			inverseJoinColumns = @JoinColumn(name = "item_id")
	)
	private Set<Item23> items = new HashSet<>();

	protected Category23() {
	}

	public Category23(String name) {
		this.name = name;
	}

	public Set<Item23> getItems() {
		return items;
	}

	@Override
	public String toString() {
		return "Category23[id=" + id + ", name=" + name + "]";
	}
}
