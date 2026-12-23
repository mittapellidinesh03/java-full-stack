package com.collectionsframework;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class ArrayListDuplicates {

	public static void main(String[] args) {
		System.out.println("-------------RemoveDuplicates-----------");
		ArrayList<Integer> l = new ArrayList(Arrays.asList(10, 20, 10, 30, 20, 40, 50));
		Set<Integer> s = new LinkedHashSet<>(l);
		for (int i = l.get(0); i < l.size(); i++) {
			if (!l.contains(i)) {
				s.add(i);
			}
		}
		System.out.println(s);
		System.out.println("---------------ThirdLargest in ArrayList------------------");
		List<Integer> l2 = Arrays.asList(10, 50, 30, 80, 50, 70, 80);
		List i = l2.reversed();
		TreeSet<Integer> s2 = new TreeSet<>(i);
		s2.pollLast();
		s2.pollLast();
		System.out.println(s2);
		System.out.println(s2.last());
		System.out.println("---------------Common in two ArrayLists------------------");
		ArrayList<Integer> l3 = new ArrayList(Arrays.asList(10, 20, 30, 40, 50));
		List<Integer> l4 = Arrays.asList(30, 40, 50, 60, 70);
		Set<Integer> s3 = new HashSet<>();
		for (int num : l3) {
			if (l4.contains(num)) {
				s3.add(num);
			}
		}
		System.out.println(s3);
		System.out.println("---------------Reverse the ArrayList------------------");
		List<Integer> l5 = new ArrayList<>();
		l5.add(10);
		l5.add(20);
		l5.add(30);
		l5.add(40);
		l5.add(50);
		List<Integer> l6 = new ArrayList<>();
		for(int j=l5.size()-1;j>=0;j--) {
			l6.add(l5.get(j));
		}
		System.out.println(l6);
	}
}
