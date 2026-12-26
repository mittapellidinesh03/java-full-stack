package com.collectionsframework;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

public class QueueDemo {

	public static void main(String[] args) {
		Queue<Integer> q = new ConcurrentLinkedQueue<>();

		q.offer(60);
		q.offer(70);
		q.offer(50);
		q.offer(40);
		q.offer(30);

		q.offer(10);
		System.out.println(q.poll()); // remove
		System.out.println(q.peek());// retrive
		System.out.println(q.remove(300));
		System.out.println(q);

		Deque<Integer> day = new ArrayDeque<>();
		day.addFirst(50);
		day.addFirst(200);
		day.addFirst(500);
		day.addLast(400);
		day.addLast(500);
		day.addLast(600);

		System.out.println(day.getFirst());
		System.out.println(day.getLast());
        day.removeFirst();
		day.removeLast();
		System.out.println(day);
	}
}
