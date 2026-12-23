package com.collectionsframework;

import java.util.ArrayList;
import java.util.Arrays;

public class ArrayListSorting {

	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<>(Arrays.asList(50, 10, 40, 20, 30));
		for (int i = 0; i < list.size(); i++) {
			for (int j = 0; j < list.size() - 1; j++) {
				if (list.get(j) > list.get(j + 1)) {
					int temp = list.get(j);
					list.set(j, list.get(j + 1));
					list.set(j + 1, temp);
				}
			}
		}
		System.out.println("Ascending:" + list);
		ArrayList<Integer> list2 = new ArrayList<>(Arrays.asList(50, 10, 40, 20, 30));
		for (int i = 0; i < list2.size(); i++) {
			for (int j = 0; j < list2.size() - 1; j++) {
				if (list2.get(j) < list2.get(j + 1)) {
					int temp = list2.get(j);
					list2.set(j, list2.get(j + 1));
					list2.set(j + 1, temp);
				}
			}
		}
		System.out.println("Decending:" + list2);
	}

}
