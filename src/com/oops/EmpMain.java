package com.oops;

public class EmpMain extends EmpService {

	public EmpMain(int empId, String empName, double salary) {
		super(empId, empName, salary);
	}

	public static void main(String[] args) {
		EmpMain em = new EmpMain(100, "tharun", 10900);
		EmpMain em1 = new EmpMain(200, "sanjay", 20000);
		EmpMain em2 = new EmpMain(300, "sai", 30000);
		EmpMain[] arr = { em, em1, em2 };

		for (EmpMain e : arr) {
     e.addEmp();
     e.checkSal();
     e.grantPromotion();
     System.out.println("---------------------------------");
		}
        em2.deleteEmp();
	}
}
