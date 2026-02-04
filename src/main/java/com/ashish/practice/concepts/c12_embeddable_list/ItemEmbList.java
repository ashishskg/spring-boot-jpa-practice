package com.ashish.practice.concepts.c12_embeddable_list;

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
@Table(name = "c12_item")
public class ItemEmbList {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String name;

	@ElementCollection
	@CollectionTable(name = "c12_item_images", joinColumns = @JoinColumn(name = "item_id"))
	@OrderColumn(name = "img_index")
	private List<ImageEmbL> images = new ArrayList<>();

	protected ItemEmbList() {
	}

	public ItemEmbList(String name) {
		this.name = name;
	}

	public List<ImageEmbL> getImages() {
		return images;
	}

	@Override
	public String toString() {
		return "ItemEmbList[id=" + id + ", name=" + name + ", images=" + images + "]";
	}
}
