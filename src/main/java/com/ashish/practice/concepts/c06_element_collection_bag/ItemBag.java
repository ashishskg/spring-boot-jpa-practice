package com.ashish.practice.concepts.c06_element_collection_bag;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OrderColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "c06_item_bag")
public class ItemBag {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String name;

	@ElementCollection
	@CollectionTable(name = "c06_item_bag_images", joinColumns = @JoinColumn(name = "item_id"))
	@OrderColumn(name = "image_index")
	private List<String> images = new ArrayList<>();

	protected ItemBag() {
	}

	public ItemBag(String name) {
		this.name = name;
	}

	public Long getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public List<String> getImages() {
		return images;
	}
}
