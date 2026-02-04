package com.ashish.practice.concepts.c18_one_to_one_join_table;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.ashish.practice.concepts.ConceptRunner;

@Component
public class C18OneToOneJoinTableRunner implements ConceptRunner {
	private final Student18Repository studentRepo;
	private final Locker18Repository lockerRepo;
	private final StudentLocker18Repository linkRepo;

	public C18OneToOneJoinTableRunner(Student18Repository studentRepo, Locker18Repository lockerRepo,
			StudentLocker18Repository linkRepo) {
		this.studentRepo = studentRepo;
		this.lockerRepo = lockerRepo;
		this.linkRepo = linkRepo;
	}

	@Override
	public String id() {
		return "c18";
	}

	@Override
	public String description() {
		return "One-to-one using @JoinTable";
	}

	@Override
	@Transactional
	public void run() {
		Student18 s = studentRepo.save(new Student18("Ashish"));
		Locker18 l = lockerRepo.save(new Locker18("L-1"));
		linkRepo.save(new StudentLocker18(s, l));

		System.out.println(linkRepo.findAll());
	}
}
