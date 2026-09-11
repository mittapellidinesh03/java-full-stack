package com.corejava;

public class Movie {
	static String movie_name;
	int year;
	float price;
	public static void main(String[] args) {
	  Movie m1=new Movie();
	  m1.movie_name="bahubali";
	  m1.year=2015;
	  m1.price=100;
	  System.out.println("movie:"+ m1.movie_name);
	  System.out.println("year:"+m1.year);
	  System.out.println("price:"+m1.price);
	  Movie m2=new Movie();
	  m2.movie_name="peddi";
	  m2.year=2026;
	  m2.price=300;
	  System.out.println("movie:"+ m2.movie_name);
	  System.out.println("year:"+m2.year);
	  System.out.println("price:"+m2.price);
	  Movie m3=new Movie();
	  m3.movie_name="durandhar";
	  m3.year=2025;
	  m3.price=380;
	  System.out.println("movie:"+ m3.movie_name);
	  System.out.println("year:"+m3.year);
	  System.out.println("price:"+m3.price);
	  
	}

}
