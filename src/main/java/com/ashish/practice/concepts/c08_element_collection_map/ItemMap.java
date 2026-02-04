package com.ashish.practice.concepts.c08_element_collection_map;

import java.util.HashMap;
import java.util.Map;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapKeyColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "c08_item_map")
public class ItemMap {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String name;

	@ElementCollection
	@CollectionTable(name = "c08_item_map_attrs", joinColumns = @JoinColumn(name = "item_id"))
	@MapKeyColumn(name = "attr_key")
	private Map<String, String> attributes = new HashMap<>();

	protected ItemMap() {
	}

	public ItemMap(String name) {
		this.name = name;
	}

	public Map<String, String> getAttributes() {
		return attributes;
	}
}
