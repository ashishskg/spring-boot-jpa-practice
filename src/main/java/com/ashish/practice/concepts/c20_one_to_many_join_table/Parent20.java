package com.ashish.practice.concepts.c20_one_to_many_join_table;

import java.util.LinkedHashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "c20_parent")
public class Parent20 {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String name;

	@OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
	@JoinTable(
			name = "c20_parent_children",
			joinColumns = @JoinColumn(name = "parent_id"),
			inverseJoinColumns = @JoinColumn(name = "child_id")
	)
	private Set<Child20> children = new LinkedHashSet<>();

	protected Parent20() {
	}

	public Parent20(String name) {
		this.name = name;
	}

	public Set<Child20> getChildren() {
		return children;
	}

	@Override
	public String toString() {
		return "Parent20[id=" + id + ", name=" + name + ", children=" + children + "]";
	}
}
