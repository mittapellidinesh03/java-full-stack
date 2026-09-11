package com.corejava;

public class Employee {
     short EmpId;
     String EmpName;
     int salary;
     byte experience;
     char grade;
     boolean permanent_status;
     void display() {
    	 System.out.println("EmpId:"+EmpId);
    	 System.out.println("EmpName:"+EmpName);
    	 System.out.println("salary:"+salary);
    	 System.out.println("experience:"+experience);
    	 System.out.println("grade:"+grade);
    	 System.out.println("permanent_status:"+permanent_status);
    	 
     }
	public static void main(String[] args) {
		Employee e =new Employee();
		Employee e1=new Employee();
		Employee e2=new Employee();
		e.EmpId=200;
		e.EmpName="chandu";
		e.salary=400000;
		e.experience=4;
		e.grade='A';
		e.permanent_status=true;
		e.display();
		e1.EmpId=201;
		e1.EmpName="Krupakar";
		e1.salary=350000;
		e1.experience=2;
		e1.grade='B';
		e1.permanent_status=false;
		e1.display();
		e2.EmpId=202;
		e2.EmpName="sanjay";
		e2.salary=300000;
		e2.experience=3;
		e2.grade='A';
		e2.permanent_status=true;
		e2.display();
       
	}

}
