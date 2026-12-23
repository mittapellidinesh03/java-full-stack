package com.collectionsframework;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class MissingNumbers {

	public static void main(String[] args) {
		List<Integer> list = new ArrayList<>();
		list.add(1);
		list.add(3);
		list.add(5);
		list.add(6);
		list.add(6);
		list.add(8);
		list.add(10);
		int min = 1;
		int max = 10;
		System.out.print("Missing Numbers of List:");
		for (int i = min; i <= max; i++) {
			if (!list.contains(i)) {
				System.out.print(i + " ");
			}

		}
		System.out.println();
		Set<Integer> s = new HashSet<>();
		s.add(10);
		s.add(20);
		s.add(30);
		s.add(40);
		s.add(50);
		Iterator<Integer> itr = s.iterator();
		while (itr.hasNext()) {
			Integer n = itr.next();
			if (n == 20 || n==40) {
				itr.remove();
			}
		}
		System.out.println(s);
	}
}
