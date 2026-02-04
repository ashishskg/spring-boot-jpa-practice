package com.ashish.practice.concepts.c01_table_per_class_implicit;

import org.springframework.data.jpa.repository.JpaRepository;

public interface BillingDetailsRepository extends JpaRepository<BillingDetails, Long> {
}
