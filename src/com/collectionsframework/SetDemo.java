package com.collectionsframework;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

public class SetDemo {

	public static void main(String[] args) {
		Set<Integer> set = new HashSet<>();
		set.add(10);// 10%16=10
		set.add(30);// 30%16=14
		set.add(50);// 50%16=2
		set.add(60);// 60%16=12
		set.add(70);// 70%16=6
		set.add(80);// 80%16=0
		set.add(80);// 80%16=0
		set.add(100);// 100%16=4
		set.add(140);// 140%16=12
		set.add(80);// 80%16=0
		
		System.out.println(set);// based on hashcode intial capacity=16
		System.out.println(set.contains(10));
		System.out.println(set.hashCode());
//		for (int s : set) {
//			if (!set.add(s)) {
//				System.out.println("Duplicates:" + s);
//			}
//		}
		Iterator<Integer> itr= set.iterator();
		while(itr.hasNext()) {
			Integer n = itr.next();
			if(n==70)
				itr.remove();
		}
		System.out.println(set);
		Set<Integer> set1 = new LinkedHashSet<>();
		set1.add(1);
		set1.add(2);
		set1.add(3);
		set1.add(5);
		set1.add(4);
		set1.add(5);
		set1.add(null);
		set1.add(null);
		set1.add(null);
		set1.add(null);
		System.out.println(set1.size());
		System.out.println(set1.contains(3));
		System.out.println(set1.remove(1));
		System.out.println(set1);// insertion order preserved
		Set<Integer> set2 = new TreeSet<>();
		set2.add(1000);
		set2.add(2000);
		set2.add(3000);
		set2.add(5000);
		set2.add(4000);
		set2.add(5000);
		set2.add(2000);
		System.out.println(set2.size());
		System.out.println(set2.contains(3000));
		System.out.println(set2.remove(1000));
		System.out.println(set2.isEmpty());
		System.out.println(set2);// Sorted Order will print
		SortedSet<Integer> set3 = new TreeSet<>();
		set3.add(1);
		set3.add(2);
		set3.add(3);
		set3.add(4);
		set3.add(5);
		System.out.println(set3.first());
		System.out.println(set3.last());
		System.out.println(set3.headSet(3));
		System.out.println(set3.tailSet(2));
		System.out.println(set3.subSet(1, 4));
		System.out.println(set3.addAll(set2));
		System.out.println(set3.contains(3));
		System.out.println(set3);
		System.out.println(set3.containsAll(set2));

	}

}
