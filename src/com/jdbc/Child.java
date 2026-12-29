package com.jdbc;

public class Child {
	private int ChildNo;
	private String ChildName;
	private int Marks;
	public Child() {
		
	}
	public Child(int childNo, String childName, int marks) {
		this.ChildNo = childNo;
		this.ChildName = childName;
		this.Marks = marks;
	}
	public int getChildNo() {
		return ChildNo;
	}
	public void setChildNo(int childNo) {
		ChildNo = childNo;
	}
	public String getChildName() {
		return ChildName;
	}
	public void setChildName(String childName) {
		ChildName = childName;
	}
	public int getMarks() {
		return Marks;
	}
	public void setMarks(int marks) {
		Marks = marks;
	}
	public String toString() {
		return ChildNo+":"+ChildName+":"+Marks;
	}
	

}
