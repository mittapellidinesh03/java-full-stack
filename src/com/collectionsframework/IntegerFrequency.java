package com.collectionsframework;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class IntegerFrequency {

	public static void main(String[] args) {
		List<Integer> list = new ArrayList<>();
		list.add(10);
		list.add(20);
		list.add(10);
		list.add(30);
		list.add(20);
		list.add(10);
		list.add(40);
		int count = 0;
		HashMap<Integer, Integer> map = new HashMap<>();
		for (int num : list) {
			if (map.containsKey(num)) {
				map.put(num, map.get(num) + 1);
				count++;
			} else {
				map.put(num, 1);
			}

		}
		System.out.println(count);
		for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
			System.out.println(entry.getKey() + "->" + entry.getValue());
		}
		int max = 0;
		int number = 0;

		for (int key : map.keySet()) {

			if (map.get(key) > max) {

				max = map.get(key);
				number = key;
			}
		}
		System.out.println("Highest frequency number: " + number);
		System.out.println("Frequency: " + max);
	}

}
