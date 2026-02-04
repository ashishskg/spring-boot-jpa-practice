package com.ashish.practice.concepts.c19a_one_to_many_bag;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "c19a_order")
public class Order19a {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String customer;

	@OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<OrderLine19a> lines = new ArrayList<>();

	protected Order19a() {
	}

	public Order19a(String customer) {
		this.customer = customer;
	}

	public void addLine(String sku, int qty) {
		lines.add(new OrderLine19a(this, sku, qty));
	}

	@Override
	public String toString() {
		return "Order19a[id=" + id + ", customer=" + customer + ", lines=" + lines + "]";
	}
}
