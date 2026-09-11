package com.corejava;

import java.util.Scanner;

public class Railway {
	static Scanner sc = new Scanner(System.in);
	String PassengerName;
	int age;
	String source;
	String destination;

	public Railway() {
		System.out.println("enter your name:");
		String name = sc.next();
		this(name);
	}

	Railway(String PassengerName) {
		System.out.println("enter your age:");
		int age = sc.nextInt();
		this(PassengerName, age);
	}

	Railway(String PassengerName, int age) {
		System.out.println("enter your source:");
		String source = sc.next();
		this(PassengerName, age, source);
	}

	Railway(String PassengerName, int age, String source) {
		System.out.println("enter your destination:");
		String destination = sc.next();
		this(PassengerName, age, source, destination);
	}

	Railway(String PassengerName, int age, String source, String destination) {
		this.PassengerName = PassengerName;
		this.age = age;
		this.source = source;
		this.destination = destination;
	}


}

class TicketDetails extends Railway {
	int ticketPrice = 500;
	int noOfTickets;

	public TicketDetails() {
		super();
	}

	TicketDetails(String PassengerName, int age, String source, String destination) {
		super(PassengerName, age, source, destination);
	}
	
	void displayBookDetails() {

		System.out.println("passengerName:" + PassengerName);
		System.out.println("age:" + age);
		System.out.println("Source:" + source);
		System.out.println("destination:" + destination);
		System.out.println("Ticket price:"+ticketPrice);
	}
	void bookTicket() {
		System.out.println("enter your no of tickets:");
		noOfTickets = sc.nextInt();
		int amount = noOfTickets * ticketPrice;
		System.out.println("TotalCost:" + amount);
	}
		public static void main(String[] args) {
			TicketDetails t = new TicketDetails();
			t.displayBookDetails();
			t.bookTicket();
		}
	}
	

