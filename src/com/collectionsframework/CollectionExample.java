package com.collectionsframework;

import java.util.ArrayList;
import java.util.Collection;

public class CollectionExample {
	public static void main(String[] args) {
		Collection<Object> c = new ArrayList<>();

		c.add(10);
		c.add(10);
		c.add("Dinesh");
		c.add(9.8f);
		c.add(867.00);
		c.add(true);
		c.add(null);
		c.add("Dinesh");
		c.add('A');
		c.add(657890432);
		for (Object o : c) {
			System.out.println(o);
		}
	}
}
