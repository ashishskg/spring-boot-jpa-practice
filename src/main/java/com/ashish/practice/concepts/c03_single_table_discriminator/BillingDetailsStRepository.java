package com.ashish.practice.concepts.c03_single_table_discriminator;

import org.springframework.data.jpa.repository.JpaRepository;

public interface BillingDetailsStRepository extends JpaRepository<BillingDetailsSt, Long> {
}
