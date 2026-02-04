package com.ashish.practice.concepts.c07_element_collection_list;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OrderColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "c07_item_list")
public class ItemList {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String name;

	@ElementCollection
	@CollectionTable(name = "c07_item_list_lines", joinColumns = @JoinColumn(name = "item_id"))
	@Column(name = "line")
	@OrderColumn(name = "line_no")
	private List<String> lines = new ArrayList<>();

	protected ItemList() {
	}

	public ItemList(String name) {
		this.name = name;
	}

	public List<String> getLines() {
		return lines;
	}
}
