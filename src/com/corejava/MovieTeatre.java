package com.corejava;

public class MovieTeatre {
	String movieName;
	String language;
	int moviePrice;

	public MovieTeatre(String movieName, String language, int moviePrice) {
		this.movieName = movieName;
		this.language = language;
		this.moviePrice = moviePrice;
	}

	public MovieTeatre(MovieTeatre m) {
		this.movieName = m.movieName;
		this.language = m.language;
		this.moviePrice = m.moviePrice;
	}

	public void display() {
		System.out.println("movieName:" + movieName);
		System.out.println("movieLanguage:" + language);
		System.out.println("moviePrice:" + moviePrice);
	}

	public static void main(String[] args) {
		MovieTeatre mt = new MovieTeatre("baahubali", "telugu", 200);
		MovieTeatre mt1 = new MovieTeatre(mt);
		mt1.moviePrice=250;
		System.out.println("*********movie  details*********");
		mt.display();
		System.out.println("********copied movie  details*********");
		mt1.display();
	}

}
