package com.ashish.practice.concepts.c25_many_to_many_ternary;

import java.util.HashSet;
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
@Table(name = "c25_category")
public class Category25 {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String name;

	@ElementCollection
	@CollectionTable(name = "c25_category_item", joinColumns = @JoinColumn(name = "category_id"))
	private Set<CategorizedItem25> categorizedItems = new HashSet<>();

	protected Category25() {
	}

	public Category25(String name) {
		this.name = name;
	}

	public Set<CategorizedItem25> getCategorizedItems() {
		return categorizedItems;
	}

	@Override
	public String toString() {
		return "Category25[id=" + id + ", name=" + name + "]";
	}
}
