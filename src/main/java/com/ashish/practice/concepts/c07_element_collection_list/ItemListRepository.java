package com.ashish.practice.concepts.c07_element_collection_list;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemListRepository extends JpaRepository<ItemList, Long> {
}
