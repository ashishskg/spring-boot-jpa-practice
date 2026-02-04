package com.ashish.practice.concepts.c19b_one_to_many_list;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "c19b_order")
public class Order19b {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String customer;

	@OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
	@OrderColumn(name = "line_index")
	private List<OrderLine19b> lines = new ArrayList<>();

	protected Order19b() {
	}

	public Order19b(String customer) {
		this.customer = customer;
	}

	public void addLine(String sku, int qty) {
		lines.add(new OrderLine19b(this, sku, qty));
	}

	@Override
	public String toString() {
		return "Order19b[id=" + id + ", customer=" + customer + ", lines=" + lines + "]";
	}
}
