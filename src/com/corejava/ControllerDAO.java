package com.corejava;

import com.corejava.model.Child;

public class ControllerDAO {

	public static void main(String[] args) {
		ChildDAO cd = new ChildDAO();
		Child c = new Child();
//		c.setChildNo(9);
		c.setChildName("vishal");
		c.setMarks(90);
//		String status= cd.InsertChild(c);
//		if(status.equals("success")) {
//			System.out.println("row inserted successfully");
//		} else {
//			System.out.println("something went wrong!!");
//		}
//		cd.deleteChildById(9);
		cd.getAllChilds();
		cd.UpdateChildById(7,c);
	}

}
