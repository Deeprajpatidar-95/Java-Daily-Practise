package com.factory_method;

public class Book 
{
	private String title;
	private String author;
	
	
	private Book(String title, String author)
	{
		this.title = title;
		this.author = author;
	}


	@Override
	public String toString() {
		return "Book [title=" + title + ", author=" + author + "]";
	}
	
	public static Book getBookObject(String title, String author)
	{
		return new Book(title, author);
	}
}
