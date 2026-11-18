package com.logicalStatements;

import java.util.Random;
import java.util.Scanner;

public class RandomNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Random r = new Random();
		System.out.println("Enter a start range of numbers:");
		int start = sc.nextInt();
		System.out.println("Enter a end range of numbers");
		int end = sc.nextInt();

		int target = r.nextInt(end - start + 1) + start;
		if (end < start) {
			System.out.println("Invalid range");
		}
		
		// Give user 3 chances to guess
		for (int i = 1; i <= 3; i++) {
			System.out.println("Guess the number=>Chance:" + i);
			int guess = sc.nextInt();
             if(guess<start || guess>end) {
            	 System.out.println("Out of range...");
             }
			if (guess == target) {
				System.out.println("Congratulation You Won..!!");
				return;
			} else if (guess < target) {
                System.out.println("Number is low!");
            } else if(guess>target){
                System.out.println("Number is  high!");
            }else {
				System.out.println("Wrong guess!");
			}

			if (i == 3) {
				System.out.println("Sorry... your chances are completed.");
				System.out.println("The correct number was: " + target);
			}
		}
}}
