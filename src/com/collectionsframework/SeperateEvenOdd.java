package com.collectionsframework;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SeperateEvenOdd {

	public static void main(String[] args) {
		ArrayList<Integer> l = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8));
		List<Integer> l2 = new ArrayList<>();
		List<Integer> l3 = new ArrayList<>();
		for (int n : l) {
			if (n%2 == 0) {
				l2.add(n);
			} else {
				l3.add(n);
			}
		}
		System.out.print("Even:" + l2);
		System.out.print("Odd:" + l3);
	}
}
