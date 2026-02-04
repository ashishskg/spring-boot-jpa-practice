package com.ashish.practice.concepts.c26_one_to_many_mapkey;

import java.util.LinkedHashMap;
import java.util.Map;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MapKey;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "c26_dept")
public class Department26 {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String name;

	@OneToMany(mappedBy = "department", cascade = CascadeType.ALL, orphanRemoval = true)
	@MapKey(name = "code")
	private Map<String, Employee26> employeesByCode = new LinkedHashMap<>();

	protected Department26() {
	}

	public Department26(String name) {
		this.name = name;
	}

	public void addEmployee(Employee26 e) {
		e.setDepartment(this);
		employeesByCode.put(e.getCode(), e);
	}

	@Override
	public String toString() {
		return "Department26[id=" + id + ", name=" + name + ", employeesByCode=" + employeesByCode + "]";
	}
}
