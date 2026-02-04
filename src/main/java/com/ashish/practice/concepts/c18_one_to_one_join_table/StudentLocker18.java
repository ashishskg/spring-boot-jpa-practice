package com.ashish.practice.concepts.c18_one_to_one_join_table;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "c18_student_locker_link")
public class StudentLocker18 {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@OneToOne
	@JoinTable(
			name = "c18_student_locker",
			joinColumns = @JoinColumn(name = "link_id"),
			inverseJoinColumns = @JoinColumn(name = "locker_id", unique = true)
	)
	private Locker18 locker;

	@OneToOne
	@JoinColumn(name = "student_id", unique = true)
	private Student18 student;

	protected StudentLocker18() {
	}

	public StudentLocker18(Student18 student, Locker18 locker) {
		this.student = student;
		this.locker = locker;
	}

	@Override
	public String toString() {
		return "StudentLocker18[id=" + id + ", student=" + student + ", locker=" + locker + "]";
	}
}
