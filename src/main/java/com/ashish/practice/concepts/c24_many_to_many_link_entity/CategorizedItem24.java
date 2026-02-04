package com.ashish.practice.concepts.c24_many_to_many_link_entity;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.MapsId;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "c24_category_item")
public class CategorizedItem24 {
	@EmbeddedId
	private CategorizedItem24Id id;

	@Column(updatable = false)
	private String addedBy;

	@Column(updatable = false)
	private Instant addedOn = Instant.now();

	@ManyToOne
	@MapsId("categoryId")
	private Category24 category;

	@ManyToOne
	@MapsId("itemId")
	private Item24 item;

	protected CategorizedItem24() {
	}

	public CategorizedItem24(String addedBy, Category24 category, Item24 item) {
		this.addedBy = addedBy;
		this.category = category;
		this.item = item;
		this.id = new CategorizedItem24Id(category.getId(), item.getId());

		category.getCategorizedItems().add(this);
		item.getCategorizedItems().add(this);
	}

	@Override
	public String toString() {
		return "CategorizedItem24[id=" + id + ", addedBy=" + addedBy + ", addedOn=" + addedOn + "]";
	}
}
