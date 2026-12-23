package com.multithreading;

class BookMyShow {
	int totalTickets = 20;

	synchronized void bookYourTickets(int tickets, String name) {
		if (tickets <= totalTickets) {
			System.out.println(
					"Congratulations!! Your " + tickets + " Tickets have been booked Sucessfully mr/ms:" + name);
			totalTickets = totalTickets - tickets;
			System.out.println("Available Total Tickets:" + totalTickets);
		} else {
			System.err.println("Sold Out / HouseFull");
			System.err.println("Available total tickets:" + totalTickets);
		}
	}
}

class Customer extends Thread {
	String Name;
	int tickets;
	BookMyShow bms;

	public Customer(String name, int tickets, BookMyShow bms) {
		super();
		this.Name = name;
		this.tickets = tickets;
		this.bms = bms;
	}

	@Override
	public void run() {
		bms.bookYourTickets(tickets, Name);
	}

}

public class MovieTicketsThread {
	static BookMyShow bms = new BookMyShow();

	public static void main(String[] args) {
		System.out.println("Welcome to Dinesh Cinemas");

		Customer c1 = new Customer("Sanjay", 7, bms);
		c1.start();
		Customer c2 = new Customer("tharun", 8, bms);
		c2.start();
		Customer c3 = new Customer("Manoj", 3, bms);
		c3.start();
		Customer c4 = new Customer("raj", 5, bms);
		c4.start();
	}

}
