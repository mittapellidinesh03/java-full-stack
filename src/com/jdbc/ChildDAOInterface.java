package com.jdbc;

public interface ChildDAOInterface {
     public String InsertChild(Child c);
     public void getAllChilds();
     public String deleteChildById(int childNo);
     public String getChildById(int childNo);
     public String UpdateChildById(int childNo,Child c);
     public String InsertChildProcedure();
     public void ReadChildsProcedure();
}
