package com.ashish.practice.concepts.c25_many_to_many_ternary;

import java.time.Instant;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Embeddable
public class CategorizedItem25 {
	@ManyToOne
	@JoinColumn(name = "item_id", nullable = false, updatable = false)
	private Item25 item;

	@ManyToOne
	@JoinColumn(name = "user_id", updatable = false)
	private User25 addedBy;

	@Column(updatable = false)
	private Instant addedOn = Instant.now();

	protected CategorizedItem25() {
	}

	public CategorizedItem25(User25 addedBy, Item25 item) {
		this.addedBy = addedBy;
		this.item = item;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (o == null || getClass() != o.getClass()) return false;
		CategorizedItem25 that = (CategorizedItem25) o;
		return Objects.equals(item, that.item) && Objects.equals(addedBy, that.addedBy)
				&& Objects.equals(addedOn, that.addedOn);
	}

	@Override
	public int hashCode() {
		return Objects.hash(item, addedBy, addedOn);
	}

	@Override
	public String toString() {
		return "CategorizedItem25[item=" + item + ", addedBy=" + addedBy + ", addedOn=" + addedOn + "]";
	}
}
