package com.corejava;


public class Movie2 {
	int movieId;
	String movieName;
	String heroineName;
	int availableSeats;
	static String theaterName = "Mamatha Theatre";

	static String managerName = "Krupakar";

	static void displayTheaterDetails() {
		System.out.println("Theatre Name:" + theaterName);
		System.out.println("manager:" + managerName);
	}

	{
		System.out.println("--------Mythri Movies-------------");
	}

	void displayMovieDetails() {
		System.out.println("movieid:" + movieId);
		System.out.println("movie:" + movieName);
		System.out.println("heroine:" + heroineName);
		System.out.println("seats:" + availableSeats);
	}

	void BookSeat(int seats) {
		availableSeats= availableSeats-seats;
		System.out.println("available seats:" + availableSeats);
	}

	static void changeManager() {
		managerName = "sanjay";
		System.out.println("changed manager name :"+managerName);
	}

	public static void main(String[] args) {
		Movie2 m1 = new Movie2();
		displayTheaterDetails();
		m1.movieId = 100;
		m1.movieName = "Rudramadevi";
		m1.heroineName = "Anushka";
		m1.availableSeats = 100;
		m1.displayMovieDetails();
		m1.BookSeat(4);
		System.out.println("seats booked for Rudramadevi:");
		Movie2 m2 = new Movie2();

		m2.movieId = 200;
		m2.movieName = "Mahanati";
		m2.heroineName = "keerthiSuresh";
		m2.availableSeats = 60;
		m2.displayMovieDetails();
		m2.BookSeat(10);
		System.out.println("seats booked for Mahanati");
		changeManager();

	}

}
