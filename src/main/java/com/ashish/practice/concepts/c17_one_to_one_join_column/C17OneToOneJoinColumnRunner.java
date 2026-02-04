package com.ashish.practice.concepts.c17_one_to_one_join_column;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.ashish.practice.concepts.ConceptRunner;

@Component
public class C17OneToOneJoinColumnRunner implements ConceptRunner {
	private final User17Repository userRepo;
	private final Profile17Repository profileRepo;

	public C17OneToOneJoinColumnRunner(User17Repository userRepo, Profile17Repository profileRepo) {
		this.userRepo = userRepo;
		this.profileRepo = profileRepo;
	}

	@Override
	public String id() {
		return "c17";
	}

	@Override
	public String description() {
		return "One-to-one using @JoinColumn";
	}

	@Override
	@Transactional
	public void run() {
		User17 u = userRepo.save(new User17("ashish"));
		profileRepo.save(new Profile17(u, "about me"));

		System.out.println(userRepo.findAll());
		System.out.println(profileRepo.findAll());
	}
}
