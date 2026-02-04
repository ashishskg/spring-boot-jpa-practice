package com.ashish.practice.concepts.c12_embeddable_list;

import jakarta.persistence.Embeddable;

@Embeddable
public class ImageEmbL {
	private String title;
	private String filename;

	protected ImageEmbL() {
	}

	public ImageEmbL(String title, String filename) {
		this.title = title;
		this.filename = filename;
	}

	@Override
	public String toString() {
		return "ImageEmbL[title=" + title + ", filename=" + filename + "]";
	}
}
