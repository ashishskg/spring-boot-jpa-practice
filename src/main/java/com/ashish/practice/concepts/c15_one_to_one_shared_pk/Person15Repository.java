package com.ashish.practice.concepts.c15_one_to_one_shared_pk;

import org.springframework.data.jpa.repository.JpaRepository;

public interface Person15Repository extends JpaRepository<Person15, Long> {
}
