package com.corejava;

public class ObjectDataTypes {
	Integer sId;
	String sNname;
	Character gender;
	String BranchName;
	static String collegeName;
	void display()
	{
		System.out.println("Studentid:"+sId);
		System.out.println("StudentName:"+sNname);
		System.out.println("gender:"+gender);
		System.out.println("Branch:"+BranchName);
	}
	
	public static void main(String[] args) {
		ObjectDataTypes obj1 =new ObjectDataTypes();
		obj1.sId=100;
		obj1.sNname="Krupakar";
		obj1.gender='M';
		obj1.BranchName="CSE";
		ObjectDataTypes obj2 =new ObjectDataTypes();
		obj2.sId=200;
		obj2.sNname="Sanjay";
		obj2.gender='F';
		obj2.BranchName="CSM";
		obj1.display();
		obj2.display();

	}

}
