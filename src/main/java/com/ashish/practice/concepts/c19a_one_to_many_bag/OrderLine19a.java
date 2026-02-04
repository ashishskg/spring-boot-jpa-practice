package com.ashish.practice.concepts.c19a_one_to_many_bag;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "c19a_order_line")
public class OrderLine19a {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne
	@JoinColumn(name = "order_id")
	private Order19a order;

	private String sku;
	private int qty;

	protected OrderLine19a() {
	}

	public OrderLine19a(Order19a order, String sku, int qty) {
		this.order = order;
		this.sku = sku;
		this.qty = qty;
	}

	@Override
	public String toString() {
		return "Line[id=" + id + ", sku=" + sku + ", qty=" + qty + "]";
	}
}
