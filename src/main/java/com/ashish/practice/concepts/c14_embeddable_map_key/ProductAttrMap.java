package com.ashish.practice.concepts.c14_embeddable_map_key;

import java.util.HashMap;
import java.util.Map;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "c14_product")
public class ProductAttrMap {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String name;

	@ElementCollection
	@CollectionTable(name = "c14_product_attrs", joinColumns = @JoinColumn(name = "product_id"))
	private Map<AttrKey, AttrValue> attributes = new HashMap<>();

	protected ProductAttrMap() {
	}

	public ProductAttrMap(String name) {
		this.name = name;
	}

	public Map<AttrKey, AttrValue> getAttributes() {
		return attributes;
	}

	@Override
	public String toString() {
		return "ProductAttrMap[id=" + id + ", name=" + name + ", attributes=" + attributes + "]";
	}
}
