package com.library.management;
import java.util.Scanner;

public class Book {
	    public int sNo;
	    public String bookName;
	    public String authorName;
	    public int bookQty;
	    public int bookQtyCopy;
	    Scanner scan = new Scanner(System.in);
	    //Constructor to take inputs from user
	    public Book()
	    {
	        System.out.println("Enter the serial no.of Book:");
	        this.sNo = scan.nextInt();
	        scan.nextLine();

	        System.out.println("Enter Book Name:");
	        this.bookName = scan.nextLine();

	        System.out.println("Enter Author Name:");
	        this.authorName = scan.nextLine();

	        System.out.println("Enter Quantity of Books:");
	        this.bookQty = scan.nextInt();
	        bookQtyCopy = this.bookQty;
	}

}
