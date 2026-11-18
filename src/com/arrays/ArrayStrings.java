package com.arrays;

public class ArrayStrings {

	public static void main(String[] args) {
		String[] arr = { "Dinesh", "sanjay", "Akhil", "vinay", "tharun" };// arr[0,1,2,3,4]
		for (String a : arr) {
			System.out.print(a + " ");
		}
		System.out.println();
		for (int i = arr.length-1; i >=0 ; i--) {
			System.out.print(arr[i] + " ");
		}
		System.out.println();
		System.out.println("-----------------------------------");
		String[] ar = new String[5];
		ar[0] = "Krupakar";
		ar[1] = "chandu";
		ar[2] = "prasad";
		ar[3] = "charan";
		ar[4] = "Manoj";

		for (int i = ar.length-1; i>=0 ; i--) {
			System.out.print(ar[i] + " ");
		}
		System.out.println();
		for (String a : ar) {
			System.out.print(a + " ");
		}
		System.out.println();
		System.out.println("***********************************");
		String[][] Array = new String[2][3];
		Array[0][0] = "Eshwar";
		Array[0][1] = "Prashanth";
		Array[0][2] = "Pavan";

		Array[1][0] = "Vamshi";
		Array[1][1] = "Hari";
		Array[1][2] = "Ganesh";
		for (String array[] : Array) {
			for (String a : array) {
				System.out.print(a + " ");
			}
			System.out.println();
		}

		for (int i = 0; i < Array.length; i++) {
			for (int j = 0; j < Array[i].length; j++) {
				System.out.print(Array[i][j] + " ");
			}
			System.out.println();
		}

		System.out.print("_____________________________________");
		System.out.println();
		String[][] Jarr = new String[2][];
		Jarr[0] = new String[3];
		Jarr[1] = new String[2];
		Jarr[0][0] = "Harsha";
		Jarr[0][1] = "Srikanth";
		Jarr[0][2] = "Karthik";

		Jarr[1][0] = "Balakrishna";
		Jarr[1][1] = "Mahesh";
		for (String jarr[] : Jarr) {
			for (String a : jarr) {
				System.out.print(a + " ");
			}
			System.out.println();
		}
		for (int i = 0; i <Jarr.length; i++) {
			for (int j = 0; j < Jarr[i].length; j++) {
				System.out.print(Jarr[i][j] + " ");
			}
			System.out.println();
			}
		}
	}

