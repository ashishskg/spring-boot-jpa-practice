package com.ashish.practice.concepts.c09_sorted_collection;

import java.util.SortedSet;
import java.util.TreeSet;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "c09_item_sortedset")
public class ItemSortedSet {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String name;

	@ElementCollection
	@CollectionTable(name = "c09_item_sortedset_values", joinColumns = @JoinColumn(name = "item_id"))
	@Column(name = "val")
	private SortedSet<String> values = new TreeSet<>();

	protected ItemSortedSet() {
	}

	public ItemSortedSet(String name) {
		this.name = name;
	}

	public SortedSet<String> getValues() {
		return values;
	}
}
