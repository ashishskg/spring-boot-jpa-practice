package com.ashish.practice.concepts.c24_many_to_many_link_entity;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "c24_category")
public class Category24 {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String name;

	@OneToMany(mappedBy = "category", cascade = CascadeType.ALL, orphanRemoval = true)
	private Set<CategorizedItem24> categorizedItems = new HashSet<>();

	protected Category24() {
	}

	public Category24(String name) {
		this.name = name;
	}

	public Long getId() {
		return id;
	}

	public Set<CategorizedItem24> getCategorizedItems() {
		return categorizedItems;
	}

	@Override
	public String toString() {
		return "Category24[id=" + id + ", name=" + name + "]";
	}
}
