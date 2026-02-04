package com.ashish.practice.concepts.c19b_one_to_many_list;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "c19b_order_line")
public class OrderLine19b {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne
	@JoinColumn(name = "order_id")
	private Order19b order;

	private String sku;
	private int qty;

	protected OrderLine19b() {
	}

	public OrderLine19b(Order19b order, String sku, int qty) {
		this.order = order;
		this.sku = sku;
		this.qty = qty;
	}

	@Override
	public String toString() {
		return "Line[id=" + id + ", sku=" + sku + ", qty=" + qty + "]";
	}
}
