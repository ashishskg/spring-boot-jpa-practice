package com.ashish.practice.concepts.c11_embeddable_set;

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
@Table(name = "c11_item")
public class ItemEmbSet {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String name;

	@ElementCollection
	@CollectionTable(name = "c11_item_images", joinColumns = @JoinColumn(name = "item_id"))
	private Set<ImageEmb> images = new HashSet<>();

	protected ItemEmbSet() {
	}

	public ItemEmbSet(String name) {
		this.name = name;
	}

	public Set<ImageEmb> getImages() {
		return images;
	}

	@Override
	public String toString() {
		return "ItemEmbSet[id=" + id + ", name=" + name + ", images=" + images + "]";
	}
}
