package com.ashish.practice.concepts.c10_order_by;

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
@Table(name = "c10_item_orderby")
public class ItemOrderBy {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String name;

	@ElementCollection
	@CollectionTable(name = "c10_item_orderby_values", joinColumns = @JoinColumn(name = "item_id"))
	@Column(name = "val")
	@OrderColumn(name = "val_index")
	private List<String> values = new ArrayList<>();

	protected ItemOrderBy() {
	}

	public ItemOrderBy(String name) {
		this.name = name;
	}

	public List<String> getValues() {
		return values;
	}
}
