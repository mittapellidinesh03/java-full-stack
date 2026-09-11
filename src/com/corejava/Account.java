package com.corejava;

public class Account {
	String Name;
	static long AccNo = 1234567890;
	int bal=9;
	String status;
	 {

		AccNo++;
	
		System.out.println("AccNo:"+AccNo);
		
	}

	void display() {
		System.out.println("Name:" + Name);
		System.out.println("bal:" + bal);
		System.out.println("status:" + status);
	}

	public static void main(String[] args) {
		Account A1 = new Account();

		A1.Name = "Krupakar";
		A1.bal = 20000;
		A1.status = "Active";

		A1.display();
		Account A2 = new Account();
		A2.Name = "Chandu";
		A2.bal = 38000;
		A2.status = "InActive";

		A2.display();
		Account A3 = new Account();
		A3.Name = "Sanjay";
		A3.bal = 10000;
		A3.status = "Active";

		A3.display();

	}

}
