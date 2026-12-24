package com.oops;

public abstract class EmpService implements EmpPortal {
	
	protected int empId;
	protected String empName;
	protected double salary;

	public EmpService(int empId, String empName, double salary)
	    {
	        this.empId = empId;
	        this.empName = empName;
	        this.salary = salary;
	    }

	@Override
	public void addEmp() {
		System.out.println("Employee Added : " + empName);
	}

	@Override
	public void deleteEmp() {
		System.out.println("Employee Deleted : " + empName);
	}

	@Override
	public void checkSal() {
		System.out.println("Salary of " + empName + " : " + salary);
	}

	@Override
	public void grantPromotion() {
		salary += 5000;
		System.out.println(empName + " Promoted. New Salary : " + salary);
	}

}
