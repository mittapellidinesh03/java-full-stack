package com.collectionsframework;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;

public class MapDemo {

	public static void main(String[] args) {
		System.out.println("===============HashMap===============");
		Map<Integer, String> map = new HashMap<>();
		map.put(104, "akhil");
		map.put(101, "ram");
		map.put(102, "raj");
		map.put(105, "sanjay");
		map.put(103, "sam");
		map.put(106, "sam");
		map.put(107, "sam");
		map.put(null, null);
		map.put(108, null);
		map.put(109, null);

		System.out.println(map.get(101));// ram
		map.remove(101);// removes 101
		System.out.println(map.containsKey(101));// false
		System.out.println(map.containsValue("ram"));// false
		System.out.println(map.keySet());// 102,103,104,105
		System.out.println(map.values());// raj,sam,akhil,sanjay
		System.out.println(map.size());// 4
		System.out.println(map.isEmpty());// false
		map.putIfAbsent(101, "ram");// puts if not there in map
		for (Map.Entry<Integer, String> e : map.entrySet()) {
			System.out.print(e.getKey() + " ");
			System.out.print(e.getValue() + " ");
		}
		System.out.println(map);
		System.out.println("===============LinkedHashMap===============");
		Map<Integer, Integer> map1 = new ConcurrentHashMap<>();
		map1.put(1, 1000);
		map1.put(2, 2000);
		map1.put(3, 3000);
		map1.put(4, 4000);
		map1.put(5, 5000);
		map1.put(6, 5000);
		map1.put(7, 5000);
	
		System.out.println(map1.get(1));// gets 1
		map1.remove(24);// removes 2
		System.out.println(map1.containsKey(3));// true
		System.out.println(map1.containsValue(3000));// true
		System.out.println(map1.keySet());// 1 2 3 4 5
		System.out.println(map1.values());// 1000,3000,4000,5000
		System.out.println(map1.size());// 4
		System.out.println(map1.isEmpty());// false
		map1.putIfAbsent(2, 2000);// puts if not there in map
		System.out.println(map1);
		Iterator<Map.Entry<Integer, Integer>> itr = map1.entrySet().iterator();

		while (itr.hasNext()) {
			Entry<Integer, Integer> entry = itr.next();
			if (entry.getKey() == 5) {
				itr.remove();
			   map1.put(9, 7000);
			}
		}
		System.out.println(map1);
		
		System.out.println("===============TreeMap===============");

		Map<Integer, Integer> map2 = new TreeMap<>();
		map2.put(1, 10);
		map2.put(2, 20);
		map2.put(3, 30);
		map2.put(4, 40);
		map2.put(5, 50);
		map2.put(6, null);
		map2.put(8, null);
		System.out.println(map2.get(1));// gets 1
		map2.remove(2);// removes 2
		System.out.println(map2.containsKey(3));// true
		System.out.println(map2.containsValue(30));// true
		System.out.println(map2.keySet());// 1 2 3 4 5
		System.out.println(map2.values());// 1000,3000,4000,5000
		System.out.println(map2.size());// 4
		System.out.println(map2.isEmpty());// false
		map2.putIfAbsent(2, 2000);// puts if not there in map
		System.out.println(map2);
		System.out.println("===============Hashtable===============");
		Map<Integer, Integer> map3 = new Hashtable<>();
		map3.put(1, 10);
		map3.put(2, 20);
		map3.put(3, 30);
		map3.put(4, 40);
		map3.put(5, 50);
		map3.put(6, 50);
		map3.put(8, 60);
		System.out.println(map3.get(1));// gets 1
		map3.remove(2);// removes 2
		System.out.println(map3.containsKey(3));// true
		System.out.println(map3.containsValue(30));// true
		System.out.println(map3.keySet());// 1 2 3 4 5
		System.out.println(map3.values());// 1000,3000,4000,5000
		System.out.println(map3.size());// 4
		System.out.println(map3.isEmpty());// false
		map3.putIfAbsent(2, 2000);// puts if not there in map
		System.out.println(map3);
		for (Integer key : map3.keySet()) {
			System.out.print(key + " ");
		}
		System.out.println();
		for (Map.Entry<Integer, Integer> e : map3.entrySet()) {
			System.out.print(e.getKey() + " ");
			System.out.print(e.getValue() + " ");
		}
		Iterator<Map.Entry<Integer, Integer>> itr1 = map3.entrySet().iterator();

		while (itr.hasNext()) {
			Entry<Integer, Integer> entry = itr.next();
			if (entry.getKey() == 5) {
				itr1.remove();
			
			}
		}
		System.out.println();
		System.out.println(map3);
	}

}
