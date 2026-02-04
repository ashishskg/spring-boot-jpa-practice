package com.ashish.practice.concepts.c26_one_to_many_mapkey;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "c26_emp")
public class Employee26 {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String code;
	private String name;

	@ManyToOne
	@JoinColumn(name = "dept_id")
	private Department26 department;

	protected Employee26() {
	}

	public Employee26(String code, String name) {
		this.code = code;
		this.name = name;
	}

	public String getCode() {
		return code;
	}

	public void setDepartment(Department26 department) {
		this.department = department;
	}

	@Override
	public String toString() {
		return "Employee26[id=" + id + ", code=" + code + ", name=" + name + "]";
	}
}
