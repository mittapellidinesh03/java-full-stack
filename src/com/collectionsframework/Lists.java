package com.collectionsframework;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.CopyOnWriteArrayList;

public class Lists {

	public static void main(String[] args) {
		List<Integer> l = new LinkedList<>();// growable Nature
		List<Integer> l2 = Arrays.asList(1000, 2000, 3000, 4000, 5000);/// cannot add or remove elements
		ArrayList<Integer> l1 = new ArrayList<>(); /// Ways of creating list
		l.add(10);
		l.add(20);
		l.add(30);
		l.add(40);
		l.add(50);
		l.add(60);
		l.add(70);
		l.add(80);
		l.add(90);
		l.add(100);
		l.set(2, 300);
		l.add(4, 500);
		l2.set(0, 100);
		System.out.println(l2.get(0));// Get element
		l2.set(2, 3500); // Replace element
//		  l2.remove(4); // Remove by index
		l2.remove(Integer.valueOf(3)); // Remove by value
		l2.contains(3500); // Check element
		l2.size(); // Number of elements
		l2.isEmpty(); // Check empty
		System.out.println(l2);
		List<Integer> l3 = new CopyOnWriteArrayList<>();
		l3.add(3);
		l3.add(1);
		l3.add(7);
		l3.add(5);
		l3.add(1, 2);
		l3.add(8);
		System.out.println(l3);
		System.out.println(l3.hashCode());
		System.out.println(l3);
		Iterator<Integer> itr = l3.iterator();
		while (itr.hasNext()) {
			Integer n = itr.next();
			if (n == 7) {
				l3.remove(1);
			}
		}

		System.out.println(l3);
//		Collections.sort(l);
//		System.out.println(Collections.max(l));
//		System.out.println(Collections.min(l));
//		Collections.frequency(l, 10);
//		System.out.println();
//		System.out.println(l);
	}

}
