package com.ashish.practice.concepts.c02_table_per_class_union;

import org.springframework.data.jpa.repository.JpaRepository;

public interface BillingDetailsUnionRepository extends JpaRepository<BillingDetailsUnion, Long> {
}
