package com.collectionsframework;

import java.util.ArrayList;
import java.util.Scanner;

public class BugTracking {

	static ArrayList<Bug> bugs = new ArrayList<>();

	static void addBug(int id, String name, String priority) {
		for (Bug b : bugs) {
			if (b.bugId == id) {
				System.out.println("Duplicate BugId!");
				return;
			}
		}
		bugs.add(new Bug(id, name, priority));
		System.out.println("Bug Added Successfully");
	}

	static void displayBugs() {
		for (Bug b : bugs) {
			System.out.println(b.bugId + " " + b.bugName + " " + b.Priority);
		}
	}

	static void removeBug(int id) {
		for (Bug b : bugs) {
			if (b.bugId == id) {
				bugs.remove(b);
				System.out.println("Bug Removed!");
				return;
			}
		}
		System.out.println("Bug Not Found!");
	}

	static void updatePriority(int id, String priority) {
		for (Bug b : bugs) {
			if (b.bugId == id) {
				b.Priority = priority;
				System.out.println("Priority Updated");
				return;
			}
		}
		System.out.println("Bug Not Found!");
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		while (true) {
			System.out.println("1.Add Bug");
			System.out.println("2.Display Bugs");
			System.out.println("3.Remove Bug");
			System.out.println("4.Update Bug");
			System.out.println("5.Exit");
			System.out.println("Enter Your Choice");
			int choice = sc.nextInt();
			switch (choice) {
			case 1:
				System.out.println("Enter an Id");
				int id = sc.nextInt();
				System.out.println("Enter a Name");
				String name = sc.next();
				System.out.println("Enter your Priority");
				String priority = sc.next();
				  addBug(id, name, priority);
				break;
			case 2:
				displayBugs();
				break;
			case 3:
				System.out.println("Enter a BugId");
				    removeBug(sc.nextInt());
				    break;
			case 4:
				System.out.println("Enter an Id and New Priority");
				id = sc.nextInt();
				priority = sc.next();
				updatePriority(id, priority);
				break;
			case 5:
				System.out.println("Thank You!");
				sc.close();
				return;
			default:
				System.out.println("Invalid Choice");
			}
		}
	}
}
