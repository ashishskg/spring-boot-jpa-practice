package com.ashish.practice.concepts.c27_many_to_many_map_ternary;

import java.util.HashMap;
import java.util.Map;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.MapKeyJoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "c27_category")
public class Category27 {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String name;

	@ManyToMany(cascade = CascadeType.PERSIST)
	@MapKeyJoinColumn(name = "item_id")
	@JoinTable(
			name = "c27_category_item",
			joinColumns = @JoinColumn(name = "category_id"),
			inverseJoinColumns = @JoinColumn(name = "user_id")
	)
	private Map<Item27, User27> itemAddedBy = new HashMap<>();

	protected Category27() {
	}

	public Category27(String name) {
		this.name = name;
	}

	public Map<Item27, User27> getItemAddedBy() {
		return itemAddedBy;
	}

	@Override
	public String toString() {
		return "Category27[id=" + id + ", name=" + name + "]";
	}
}
