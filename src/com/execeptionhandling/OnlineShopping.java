package com.execeptionhandling;

public class OnlineShopping {

	public static void main(String[] args) {
//		String prices[] = { "100", "200", "300" };
//
//		try {
//			int price = Integer.parseInt("abc");
//			System.out.println("price:" + price);
//
//		} catch (NumberFormatException n) {
//			System.err.println("invalid product price " + n.toString());
//		}
//		try {
//			System.out.println("product :" + prices[5]);
//		} catch (ArrayIndexOutOfBoundsException e) {
//			System.err.println("invalid product " + e.toString());
//		}
//
//		try {
//			int quantity = -5;
//			if (quantity <= 0) {
//				throw new IllegalArgumentException("quantity must be positive ");
//			}
//		} catch (IllegalArgumentException i) {
//			System.err.println("invalid quantity " + i.toString());
//		}
//		System.out.println("Thanks For Shopping!!!");
		try {
			try {
				throw new ArithmeticException("first");
			} finally {
				throw new NullPointerException("second");
			}
		}catch(ArithmeticException e) {
			System.out.println(e.getMessage());
		}
	}
}
