package com.collectionsframework;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;

public class TestCollection2 {

	public static void main(String[] args) {

		Collection<Integer> c1 = new LinkedList<>();
		c1.add(10); // 31 *1 + 10=41
		c1.add(20); // 31*41+20=1291
		System.out.println(c1.hashCode());
		Collection<Integer> c2 = new LinkedList<>();
		c2.add(20);// 31*1+20=51
		c2.add(10);// 51*31+10=1591
		System.out.println(c2.hashCode());
		System.out.println(c1.equals(c2));
		Collection<Character> c3 = new LinkedList<>();
		c3.add('A');// 31*1+65=96
		c3.add('a');// 31*96+97=3073
		System.out.println(c3.hashCode());
		Collection<String> c4 = new LinkedList<>();
		c4.add("cat");// 31*31*67+31*65+116=98293
		System.out.println(c4.hashCode());
		Collection<String> names = new LinkedList<>();
//		names.add("springboot");
		if (names.isEmpty()) {
			names.add("java");
			names.add("react");
			names.add("html-css");
			names.add("javaScript");
			names.add("boostrap");
			names.add("DSA");
		}
		Iterator<String> itr = names.iterator();
		while (itr.hasNext()) {
			System.out.println(itr.next());
		}
		System.out.println("---------========---------========--------");
		for (String name : names) {
			System.out.println(name);
		}
		System.out.println("----------------==============-------------");
		System.out.println(names);
	}

}
