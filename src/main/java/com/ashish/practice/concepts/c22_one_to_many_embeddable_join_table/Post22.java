package com.ashish.practice.concepts.c22_one_to_many_embeddable_join_table;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OrderColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "c22_post")
public class Post22 {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String title;

	@ElementCollection
	@CollectionTable(name = "c22_post_tags", joinColumns = @JoinColumn(name = "post_id"))
	@OrderColumn(name = "tag_index")
	private List<Tag22> tags = new ArrayList<>();

	protected Post22() {
	}

	public Post22(String title) {
		this.title = title;
	}

	public List<Tag22> getTags() {
		return tags;
	}

	@Override
	public String toString() {
		return "Post22[id=" + id + ", title=" + title + ", tags=" + tags + "]";
	}
}
