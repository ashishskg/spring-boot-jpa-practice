package com.ashish.practice.concepts.c11_embeddable_set;

import jakarta.persistence.Embeddable;

@Embeddable
public class ImageEmb {
	private String title;
	private String filename;
	private int width;
	private int height;

	protected ImageEmb() {
	}

	public ImageEmb(String title, String filename, int width, int height) {
		this.title = title;
		this.filename = filename;
		this.width = width;
		this.height = height;
	}

	public String getTitle() {
		return title;
	}

	public String getFilename() {
		return filename;
	}

	public int getWidth() {
		return width;
	}

	public int getHeight() {
		return height;
	}

	@Override
	public String toString() {
		return "ImageEmb[title=" + title + ", filename=" + filename + ", width=" + width + ", height=" + height + "]";
	}
}
