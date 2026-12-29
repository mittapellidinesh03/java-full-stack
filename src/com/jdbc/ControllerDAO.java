package com.jdbc;

public class ControllerDAO {

	public static void main(String[] args) {
		ChildDAO cd = new ChildDAO();
		Child c = new Child();
		c.setChildNo(11);
		c.setChildName("Akhil");
		c.setMarks(90);
		String status= cd.InsertChild(c);
//		if(status.equals("success")) {
//			System.out.println("row inserted successfully");
//		} else {
//			System.out.println("something went wrong!!");
//		}
//		cd.deleteChildById(9);
		cd.getAllChilds();
//		cd.InsertChildProcedure();
	//	cd.ReadChildsProcedure();
		
		//cd.UpdateChildById(7,c);
	}

}
