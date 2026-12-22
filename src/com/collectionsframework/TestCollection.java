package com.collectionsframework;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollection {

	public static void main(String[] args) {
		Collection<Integer> c = new ArrayList<>();
//		c.add("Dinesh");
//		c.add("Sanjay");
//		c.add("Krupakar");
		c.add(123456);
//		c.add(23.45);
//		c.add(23.5f);
//		c.add(true);
//		c.add('J');
		c.add(10);
		c.add(null);
		System.out.println(c);
		Collection<String> veg = new ArrayList<>();
		veg.add("potato");
		veg.add("paneer");
		veg.add("tamato");
		veg.add("Brinjal");
		veg.add("Brinjal");
		veg.add("Egg");
		veg.add(null);

		Collection<String> nonveg = new ArrayList<>();
		nonveg.add("Mutton");
		nonveg.add("Chicken");
		nonveg.add("Egg");
		nonveg.add("Fish");
		nonveg.add("Fish");
		nonveg.add(null);
		System.out.println(veg);
		System.out.println(nonveg);
		System.out.println("--------------------------------");
		Collection<String> curries = new ArrayList<>();
		curries.addAll(veg);
		System.out.println(curries);
		curries.addAll(nonveg);
		veg.remove("Brinjal");

		System.out.println(curries);
		System.out.println(curries.containsAll(nonveg));
		System.out.println(curries);
		System.out.println(nonveg);
	}

}
