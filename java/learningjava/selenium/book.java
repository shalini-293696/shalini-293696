package learningjava.selenium;

import java.awt.print.Book;

public class book {
	
	public String author;
	public String title;
	public String price;
	
	//constructor to initization the book details
	
	public book (String author,String title,String price) {
		this.author=author;
		this.price=price;
		this.title=title;	
	}
	
	//The request method to display the book details
	
	public void displaybook() {
		System.out.println("book details");
		System.out.println("----------");
		System.out.println("Title: "+this.title);
		System.out.println("author:"+this.author);
		System.out.println("price:$"+this.price);

		
	}
	
	// The main method to execute and test the code

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Book fn = new Book();
		
		}
}
