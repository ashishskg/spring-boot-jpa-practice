package com.ashish.practice.concepts.c24_many_to_many_link_entity;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class CategorizedItem24Id implements Serializable {
	@Column(name = "category_id")
	private Long categoryId;

	@Column(name = "item_id")
	private Long itemId;

	protected CategorizedItem24Id() {
	}

	public CategorizedItem24Id(Long categoryId, Long itemId) {
		this.categoryId = categoryId;
		this.itemId = itemId;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (o == null || getClass() != o.getClass()) return false;
		CategorizedItem24Id that = (CategorizedItem24Id) o;
		return Objects.equals(categoryId, that.categoryId) && Objects.equals(itemId, that.itemId);
	}

	@Override
	public int hashCode() {
		return Objects.hash(categoryId, itemId);
	}
}
