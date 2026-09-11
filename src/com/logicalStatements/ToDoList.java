package com.logicalStatements;

import java.util.Scanner;

public class ToDoList {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter your time:");
		int t = sc.nextInt();
		if (t >= 5 && t <= 6) {
			System.out.println("Doing workout");
		} else if (t > 6 && t <= 7) {
			System.out.println("freshUp");
		} else if (t > 7 && t <= 8) {
			System.out.println("Breakfast");
		} else if (t > 8 && t <= 12) {
			System.out.println("coaching at Vcube");
		} else if (t > 12 && t <= 13) {
			System.out.println("lunch");
		} else if (t > 13 && t <= 15) {
			System.out.println("mid day sleep");
		} else if (t > 15 && t <= 16) {
			System.out.println("tea & snack time");
		} else if (t > 16 && t <= 18) {
			System.out.println("going outside chilling with frnds");
		} else if (t > 18 && t <= 21) {
			System.out.println("java & MySql practice");
		} else {
			System.out.println("Sleep....");
		}
	}

}
